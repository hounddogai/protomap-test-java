package com.acme.finance.regreport.validation.milestone;

/** One step of the validation milestone calculation. */
public interface ValidationMilestoneModifier {
    String describe();

    double adjust(ValidationMilestone item, double value);
}
