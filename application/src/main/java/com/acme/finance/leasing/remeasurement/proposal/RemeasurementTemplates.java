package com.acme.finance.leasing.remeasurement.proposal;

public final class RemeasurementTemplates {
    private RemeasurementTemplates() {}

    /** Starts a remeasurement template in status planned. */
    public static RemeasurementTemplate newRemeasurementTemplate(String code, String title) {
        return new RemeasurementTemplate(code, title, 0, "", "", 0.0, 0, RemeasurementTemplateStatus.PLANNED);
    }
}
