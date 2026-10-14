package com.acme.finance.regreport.validation.validationtemplate;

/** One step of the rolling validation policy calculation. */
public interface RollingValidationPolicyAdjuster {
    String describe();

    double adjust(RollingValidationPolicy item, double value);
}
