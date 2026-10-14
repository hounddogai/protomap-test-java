package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.List;

/** A rule a bank statement digest must pass. Check returns its problems, or none. */
public interface BankStatementDigestRule {
    List<String> check(BankStatementDigest item);
}
