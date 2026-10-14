package com.acme.finance.spendctl.policybreach.baseline;

public final class FallbackPolicyBreachRecords {
    private FallbackPolicyBreachRecords() {}

    /** Starts a fallback policy breach record in status open. */
    public static FallbackPolicyBreachRecord newFallbackPolicyBreachRecord(String code, String title) {
        return new FallbackPolicyBreachRecord(code, title, 0, 0, "", 0, 0, "", FallbackPolicyBreachRecordStatus.OPEN);
    }
}
