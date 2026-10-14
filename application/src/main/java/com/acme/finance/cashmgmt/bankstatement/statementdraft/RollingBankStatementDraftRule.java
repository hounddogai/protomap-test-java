package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import java.util.List;

/** A rule a rolling bank statement draft must pass. Check returns its problems, or none. */
public interface RollingBankStatementDraftRule {
    List<String> check(RollingBankStatementDraft item);
}
