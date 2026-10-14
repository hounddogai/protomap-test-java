package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.List;

/** A rule a bank statement review must pass. Check returns its problems, or none. */
public interface BankStatementReviewRule {
    List<String> check(BankStatementReview item);
}
