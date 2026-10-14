package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.List;

/** A rule a bank statement entry must pass. Check returns its problems, or none. */
public interface BankStatementEntryRule {
    List<String> check(BankStatementEntry item);
}
