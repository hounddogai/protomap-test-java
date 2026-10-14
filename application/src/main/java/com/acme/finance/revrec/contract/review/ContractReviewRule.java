package com.acme.finance.revrec.contract.review;

import java.util.List;

/** A rule a contract review must pass. Check returns its problems, or none. */
public interface ContractReviewRule {
    List<String> check(ContractReview item);
}
