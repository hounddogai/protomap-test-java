package com.acme.finance.cashmgmt.bankstatement.claim;

import java.util.List;

/** A rule a fallback bank statement record must pass. Check returns its problems, or none. */
public interface FallbackBankStatementRecordRule {
    List<String> check(FallbackBankStatementRecord item);
}
