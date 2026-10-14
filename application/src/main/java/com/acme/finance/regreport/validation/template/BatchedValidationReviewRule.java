package com.acme.finance.regreport.validation.template;

import java.util.List;

/** A rule a batched validation review must pass. Check returns its problems, or none. */
public interface BatchedValidationReviewRule {
    List<String> check(BatchedValidationReview item);
}
