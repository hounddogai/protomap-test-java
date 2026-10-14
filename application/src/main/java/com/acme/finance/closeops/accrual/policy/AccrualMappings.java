package com.acme.finance.closeops.accrual.policy;

public final class AccrualMappings {
    private AccrualMappings() {}

    /** Starts a accrual mapping in status requested. */
    public static AccrualMapping newAccrualMapping(String code, String label) {
        return new AccrualMapping(code, label, 0.0, 0, "", false, false, "", AccrualMappingStatus.REQUESTED);
    }
}
