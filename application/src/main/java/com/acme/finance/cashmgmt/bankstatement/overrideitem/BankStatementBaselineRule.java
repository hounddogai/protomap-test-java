package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.List;

/** A rule a bank statement baseline must pass. Check returns its problems, or none. */
public interface BankStatementBaselineRule {
    List<String> check(BankStatementBaseline item);
}
