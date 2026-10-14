package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.List;

/** A rule a capped bank statement digest must pass. Check returns its problems, or none. */
public interface CappedBankStatementDigestRule {
    List<String> check(CappedBankStatementDigest item);
}
