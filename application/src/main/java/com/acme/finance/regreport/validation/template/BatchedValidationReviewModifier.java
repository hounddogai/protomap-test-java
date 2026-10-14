package com.acme.finance.regreport.validation.template;

/** One step of the batched validation review calculation. */
public interface BatchedValidationReviewModifier {
    String describe();

    double adjust(BatchedValidationReview item, double value);
}
