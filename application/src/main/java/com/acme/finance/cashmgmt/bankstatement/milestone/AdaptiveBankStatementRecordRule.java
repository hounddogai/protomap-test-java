package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.List;

/** A rule a adaptive bank statement record must pass. Check returns its problems, or none. */
public interface AdaptiveBankStatementRecordRule {
    List<String> check(AdaptiveBankStatementRecord item);
}
