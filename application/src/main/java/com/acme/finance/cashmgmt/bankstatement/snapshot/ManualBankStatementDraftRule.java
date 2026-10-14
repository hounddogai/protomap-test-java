package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.List;

/** A rule a manual bank statement draft must pass. Check returns its problems, or none. */
public interface ManualBankStatementDraftRule {
    List<String> check(ManualBankStatementDraft item);
}
