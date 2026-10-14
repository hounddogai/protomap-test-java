package com.acme.finance.taxops.filing.manifest;

public final class FilingTargets {
    private FilingTargets() {}

    /** Starts a filing target in status requested. */
    public static FilingTarget newFilingTarget(String code, String name) {
        return new FilingTarget(code, name, 0.0, 0, 0, 0, "", 0, FilingTargetStatus.REQUESTED);
    }
}
