package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.List;

/** A rule a bank statement record must pass. Check returns its problems, or none. */
public interface BankStatementRecordRule {
    List<String> check(BankStatementRecord item);
}
