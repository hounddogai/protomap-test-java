package com.acme.finance.leasing.remeasurement.remeasurementsummary;

public final class RemeasurementSegments {
    private RemeasurementSegments() {}

    /** Starts a remeasurement segment in status requested. */
    public static RemeasurementSegment newRemeasurementSegment(String code, String title) {
        return new RemeasurementSegment(code, title, "", "", "", 0, RemeasurementSegmentStatus.REQUESTED);
    }
}
