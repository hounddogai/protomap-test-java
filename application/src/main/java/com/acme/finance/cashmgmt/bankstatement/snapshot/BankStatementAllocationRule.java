package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.List;

/** A rule a bank statement allocation must pass. Check returns its problems, or none. */
public interface BankStatementAllocationRule {
    List<String> check(BankStatementAllocation item);
}
