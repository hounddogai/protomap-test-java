package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.List;

/** A rule a bank statement bundle must pass. Check returns its problems, or none. */
public interface BankStatementBundleRule {
    List<String> check(BankStatementBundle item);
}
