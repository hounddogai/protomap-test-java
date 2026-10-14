package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.List;

/** A rule a legacy bank statement rule must pass. Check returns its problems, or none. */
public interface LegacyBankStatementRuleRule {
    List<String> check(LegacyBankStatementRule item);
}
