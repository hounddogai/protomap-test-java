package com.acme.finance.spendctl.policybreach.rollup;

public final class ManualPolicyBreachRecords {
    private ManualPolicyBreachRecords() {}

    /** Starts a manual policy breach record in status open. */
    public static ManualPolicyBreachRecord newManualPolicyBreachRecord(String code, String name) {
        return new ManualPolicyBreachRecord(
                code,
                name,
                0.0,
                0,
                "",
                0,
                "",
                0.0,
                "",
                ManualPolicyBreachRecordStatus.OPEN);
    }
}
