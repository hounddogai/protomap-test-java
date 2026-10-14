package com.acme.finance.regreport.template.policy;

/** One step of the rolling template policy calculation. */
public interface RollingTemplatePolicyFactor {
    String describe();

    double adjust(RollingTemplatePolicy item, double value);
}
