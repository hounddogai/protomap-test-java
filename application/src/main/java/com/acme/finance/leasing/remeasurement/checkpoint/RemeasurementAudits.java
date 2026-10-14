package com.acme.finance.leasing.remeasurement.checkpoint;

public final class RemeasurementAudits {
    private RemeasurementAudits() {}

    /** Starts a remeasurement audit in status draft. */
    public static RemeasurementAudit newRemeasurementAudit(String code, String name) {
        return new RemeasurementAudit(code, name, 0.0, "", "", 0.0, RemeasurementAuditStatus.DRAFT);
    }
}
