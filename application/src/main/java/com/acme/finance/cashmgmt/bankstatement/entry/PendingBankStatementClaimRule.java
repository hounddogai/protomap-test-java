package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.List;

/** A rule a pending bank statement claim must pass. Check returns its problems, or none. */
public interface PendingBankStatementClaimRule {
    List<String> check(PendingBankStatementClaim item);
}
