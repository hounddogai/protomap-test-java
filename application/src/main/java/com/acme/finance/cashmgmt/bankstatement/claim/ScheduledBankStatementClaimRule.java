package com.acme.finance.cashmgmt.bankstatement.claim;

import java.util.List;

/** A rule a scheduled bank statement claim must pass. Check returns its problems, or none. */
public interface ScheduledBankStatementClaimRule {
    List<String> check(ScheduledBankStatementClaim item);
}
