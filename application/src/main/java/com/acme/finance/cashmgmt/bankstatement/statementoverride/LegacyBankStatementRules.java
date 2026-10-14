package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;

public final class LegacyBankStatementRules {
    private LegacyBankStatementRules() {}

    /** Starts a legacy bank statement rule in status created. */
    public static LegacyBankStatementRule newLegacyBankStatementRule(String code, String label) {
        return new LegacyBankStatementRule(
                code,
                label,
                0.0,
                0.0,
                new ArrayList<>(),
                "",
                0,
                0.0,
                LegacyBankStatementRuleStatus.CREATED);
    }
}
