package com.acme.finance.regreport.validation.request;

import java.util.List;

/** A rule a validation review must pass. Check returns its problems, or none. */
public interface ValidationReviewRule {
    List<String> check(ValidationReview item);
}
