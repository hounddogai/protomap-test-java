package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.List;

/** A rule a bank statement draft must pass. Check returns its problems, or none. */
public interface BankStatementDraftRule {
    List<String> check(BankStatementDraft item);
}
