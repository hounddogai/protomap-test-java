package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.List;

/** A rule a bank statement snapshot must pass. Check returns its problems, or none. */
public interface BankStatementSnapshotRule {
    List<String> check(BankStatementSnapshot item);
}
