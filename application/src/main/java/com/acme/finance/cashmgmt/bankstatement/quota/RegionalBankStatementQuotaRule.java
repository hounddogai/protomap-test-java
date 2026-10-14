package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.List;

/** A rule a regional bank statement quota must pass. Check returns its problems, or none. */
public interface RegionalBankStatementQuotaRule {
    List<String> check(RegionalBankStatementQuota item);
}
