package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.HashMap;

public final class PolicyBreachRecords {
    private PolicyBreachRecords() {}

    /** Starts a policy breach record in status idle. */
    public static PolicyBreachRecord newPolicyBreachRecord(String code, String label) {
        return new PolicyBreachRecord(
                code,
                label,
                false,
                new HashMap<>(),
                0.0,
                false,
                "",
                PolicyBreachRecordStatus.IDLE);
    }
}
