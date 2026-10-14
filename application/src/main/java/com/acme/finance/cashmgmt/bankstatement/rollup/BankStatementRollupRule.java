package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.List;

/** A rule a bank statement rollup must pass. Check returns its problems, or none. */
public interface BankStatementRollupRule {
    List<String> check(BankStatementRollup item);
}
