package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.List;

/** A rule a bank statement override must pass. Check returns its problems, or none. */
public interface BankStatementOverrideRule {
    List<String> check(BankStatementOverride item);
}
