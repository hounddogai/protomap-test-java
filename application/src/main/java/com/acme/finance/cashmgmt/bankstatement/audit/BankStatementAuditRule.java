package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.List;

/** A rule a bank statement audit must pass. Check returns its problems, or none. */
public interface BankStatementAuditRule {
    List<String> check(BankStatementAudit item);
}
