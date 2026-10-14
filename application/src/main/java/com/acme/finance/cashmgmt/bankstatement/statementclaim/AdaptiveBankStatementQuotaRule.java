package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.List;

/** A rule a adaptive bank statement quota must pass. Check returns its problems, or none. */
public interface AdaptiveBankStatementQuotaRule {
    List<String> check(AdaptiveBankStatementQuota item);
}
