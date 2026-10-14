package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.List;

/** A rule a bank statement claim must pass. Check returns its problems, or none. */
public interface BankStatementClaimRule {
    List<String> check(BankStatementClaim item);
}
