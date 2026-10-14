package com.acme.finance.cashmgmt.bankstatement.variance;

public final class BankStatementRules {
    private BankStatementRules() {}

    /** Starts a bank statement rule in status proposed. */
    public static BankStatementRule newBankStatementRule(String code, String label) {
        return new BankStatementRule(code, label, "", "", 0, BankStatementRuleStatus.PROPOSED);
    }
}
