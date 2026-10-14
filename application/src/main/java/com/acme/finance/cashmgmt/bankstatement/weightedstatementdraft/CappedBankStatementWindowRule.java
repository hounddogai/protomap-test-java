package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.List;

/** A rule a capped bank statement window must pass. Check returns its problems, or none. */
public interface CappedBankStatementWindowRule {
    List<String> check(CappedBankStatementWindow item);
}
