package com.acme.finance.regreport.validation.rollup;

public final class RegionalValidationTargets {
    private RegionalValidationTargets() {}

    /** Starts a regional validation target in status open. */
    public static RegionalValidationTarget newRegionalValidationTarget(String code, String name) {
        return new RegionalValidationTarget(code, name, 0, 0.0, false, "", 0, RegionalValidationTargetStatus.OPEN);
    }
}
