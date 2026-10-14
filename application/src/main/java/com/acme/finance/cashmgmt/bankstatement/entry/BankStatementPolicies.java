package com.acme.finance.cashmgmt.bankstatement.entry;

public final class BankStatementPolicies {
    private BankStatementPolicies() {}

    /** Starts a bank statement policy in status requested. */
    public static BankStatementPolicy newBankStatementPolicy(String code, String name) {
        return new BankStatementPolicy(
                code,
                name,
                0.0,
                false,
                0.0,
                "",
                "",
                0,
                false,
                "",
                BankStatementPolicyStatus.REQUESTED);
    }
}
