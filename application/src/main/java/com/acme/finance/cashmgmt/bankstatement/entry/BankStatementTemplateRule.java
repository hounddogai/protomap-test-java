package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.List;

/** A rule a bank statement template must pass. Check returns its problems, or none. */
public interface BankStatementTemplateRule {
    List<String> check(BankStatementTemplate item);
}
