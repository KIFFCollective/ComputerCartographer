package net.jonko0493.computercartographer.integration;

import org.joml.Vector3d;

import java.awt.*;
import java.util.ArrayList;

public interface IMapIntegration {
    boolean init();
    String getName();
    String[] getAvailableMaps();
    String getCurrentMap();
    /** Id of the map for the given level (a ServerLevel), or null if none. Read only. */
    String getActiveMap(Object level);
    /** Hint used to choose a default map: prefer the map of this level. */
    default void setPreferredLevel(Object level) {}
    boolean setCurrentMap(String world);
    boolean addMarkerSet(String setName, String label);
    boolean removeMarkerSet(String setName);
    String[] getMarkerSets();
    boolean clearMarkerSet(String setName);
    boolean addPOIMarker(String markerSet, String id, String label, String detail, String icon, double x, double y, double z);
    boolean addLineMarker(String markerSet, String id, String label, String detail, Color color, int width, ArrayList<Vector3d> points);
    boolean addCircleMarker(String markerSet, String id, String label, String detail, Color lineColor, Color fillColor, int lineWidth, double x, double y, double z, double radius);
    boolean addRectangleMarker(String markerSet, String id, String label, String detail, Color lineColor, Color fillColor, int lineWidth, double x1, double z1, double x2, double z2);
    boolean addAreaMarker(String markerSet, String id, String label, String detail, Color lineColor, Color fillColor, int lineWidth, ArrayList<Vector3d> points);
    boolean removeMarker(String markerSet, String id);
}
