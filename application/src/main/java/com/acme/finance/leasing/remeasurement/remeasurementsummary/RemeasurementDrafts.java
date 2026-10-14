package com.acme.finance.leasing.remeasurement.remeasurementsummary;

public final class RemeasurementDrafts {
    private RemeasurementDrafts() {}

    /** Starts a remeasurement draft in status planned. */
    public static RemeasurementDraft newRemeasurementDraft(String code, String name) {
        return new RemeasurementDraft(code, name, 0.0, false, 0.0, 0, 0.0, RemeasurementDraftStatus.PLANNED);
    }
}
