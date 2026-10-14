package com.acme.finance.credit.creditline.quota;

public final class ManualCreditLineGroups {
    private ManualCreditLineGroups() {}

    /** Starts a manual credit line group in status created. */
    public static ManualCreditLineGroup newManualCreditLineGroup(String code, String name) {
        return new ManualCreditLineGroup(
                code,
                name,
                "",
                "",
                "",
                0,
                0,
                0.0,
                "",
                0,
                "",
                ManualCreditLineGroupStatus.CREATED);
    }
}
