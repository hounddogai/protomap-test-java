package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.List;

/** A rule a fallback bank statement review must pass. Check returns its problems, or none. */
public interface FallbackBankStatementReviewRule {
    List<String> check(FallbackBankStatementReview item);
}
