package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.List;

/** A rule a bank statement notice must pass. Check returns its problems, or none. */
public interface BankStatementNoticeRule {
    List<String> check(BankStatementNotice item);
}
