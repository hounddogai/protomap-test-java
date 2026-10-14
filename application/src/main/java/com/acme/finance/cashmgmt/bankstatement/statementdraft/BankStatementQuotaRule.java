package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import java.util.List;

/** A rule a bank statement quota must pass. Check returns its problems, or none. */
public interface BankStatementQuotaRule {
    List<String> check(BankStatementQuota item);
}
