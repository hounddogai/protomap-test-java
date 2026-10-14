package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.List;

/** A rule a regional bank statement review must pass. Check returns its problems, or none. */
public interface RegionalBankStatementReviewRule {
    List<String> check(RegionalBankStatementReview item);
}
