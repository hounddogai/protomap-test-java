package com.acme.finance.credit.exposure.group;

public final class ExposureGroups {
    private ExposureGroups() {}

    /** Starts a exposure group in status open. */
    public static ExposureGroup newExposureGroup(String code, String label) {
        return new ExposureGroup(code, label, false, 0.0, 0, ExposureGroupStatus.OPEN);
    }
}
