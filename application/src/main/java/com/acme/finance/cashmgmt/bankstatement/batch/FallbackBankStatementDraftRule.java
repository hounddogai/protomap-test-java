package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.List;

/** A rule a fallback bank statement draft must pass. Check returns its problems, or none. */
public interface FallbackBankStatementDraftRule {
    List<String> check(FallbackBankStatementDraft item);
}
