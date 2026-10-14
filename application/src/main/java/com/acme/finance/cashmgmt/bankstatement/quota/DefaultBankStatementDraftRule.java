package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.List;

/** A rule a default bank statement draft must pass. Check returns its problems, or none. */
public interface DefaultBankStatementDraftRule {
    List<String> check(DefaultBankStatementDraft item);
}
