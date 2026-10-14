package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.List;

/** A rule a scheduled bank statement agreement must pass. Check returns its problems, or none. */
public interface ScheduledBankStatementAgreementRule {
    List<String> check(ScheduledBankStatementAgreement item);
}
