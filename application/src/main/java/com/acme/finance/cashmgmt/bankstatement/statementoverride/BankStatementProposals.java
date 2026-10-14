package com.acme.finance.cashmgmt.bankstatement.statementoverride;

public final class BankStatementProposals {
    private BankStatementProposals() {}

    /** Starts a bank statement proposal in status requested. */
    public static BankStatementProposal newBankStatementProposal(String code, String title) {
        return new BankStatementProposal(
                code,
                title,
                0.0,
                "",
                0,
                "",
                0.0,
                "",
                0,
                false,
                0.0,
                BankStatementProposalStatus.REQUESTED);
    }
}
