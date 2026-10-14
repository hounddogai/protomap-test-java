package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public final class LegacyBankStatementPolicies {
    private LegacyBankStatementPolicies() {}

    /** Starts a legacy bank statement policy in status requested. */
    public static LegacyBankStatementPolicy newLegacyBankStatementPolicy(String code, String label) {
        return new LegacyBankStatementPolicy(
                code,
                label,
                "",
                0.0,
                "",
                0.0,
                "",
                0,
                0,
                LegacyBankStatementPolicyStatus.REQUESTED);
    }
}
