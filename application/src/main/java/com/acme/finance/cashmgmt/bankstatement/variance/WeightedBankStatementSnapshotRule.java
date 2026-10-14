package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.List;

/** A rule a weighted bank statement snapshot must pass. Check returns its problems, or none. */
public interface WeightedBankStatementSnapshotRule {
    List<String> check(WeightedBankStatementSnapshot item);
}
