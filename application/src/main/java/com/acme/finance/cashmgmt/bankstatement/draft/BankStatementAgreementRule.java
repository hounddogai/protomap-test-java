package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.List;

/** A rule a bank statement agreement must pass. Check returns its problems, or none. */
public interface BankStatementAgreementRule {
    List<String> check(BankStatementAgreement item);
}
