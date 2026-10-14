package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.HashMap;

public final class ManualBankStatementGroups {
    private ManualBankStatementGroups() {}

    /** Starts a manual bank statement group in status requested. */
    public static ManualBankStatementGroup newManualBankStatementGroup(String code, String name) {
        return new ManualBankStatementGroup(
                code,
                name,
                false,
                new HashMap<>(),
                0,
                0,
                0.0,
                ManualBankStatementGroupStatus.REQUESTED);
    }
}
