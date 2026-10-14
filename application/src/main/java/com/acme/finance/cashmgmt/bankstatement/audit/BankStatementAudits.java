package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;

public final class BankStatementAudits {
    private BankStatementAudits() {}

    /** Starts a bank statement audit in status requested. */
    public static BankStatementAudit newBankStatementAudit(String code, String title) {
        return new BankStatementAudit(
                code,
                title,
                "",
                false,
                "",
                new ArrayList<>(),
                "",
                0.0,
                0.0,
                BankStatementAuditStatus.REQUESTED);
    }
}
