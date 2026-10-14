package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.List;

/** A rule a strict bank statement draft must pass. Check returns its problems, or none. */
public interface StrictBankStatementDraftRule {
    List<String> check(StrictBankStatementDraft item);
}
