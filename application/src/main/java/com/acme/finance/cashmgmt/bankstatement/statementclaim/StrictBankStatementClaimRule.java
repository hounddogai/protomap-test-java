package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.List;

/** A rule a strict bank statement claim must pass. Check returns its problems, or none. */
public interface StrictBankStatementClaimRule {
    List<String> check(StrictBankStatementClaim item);
}
