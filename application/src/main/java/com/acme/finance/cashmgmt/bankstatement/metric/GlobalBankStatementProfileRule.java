package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.List;

/** A rule a global bank statement profile must pass. Check returns its problems, or none. */
public interface GlobalBankStatementProfileRule {
    List<String> check(GlobalBankStatementProfile item);
}
