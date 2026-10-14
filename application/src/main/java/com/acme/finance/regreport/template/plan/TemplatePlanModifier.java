package com.acme.finance.regreport.template.plan;

/** One step of the template plan calculation. */
public interface TemplatePlanModifier {
    String describe();

    double adjust(TemplatePlan item, double value);
}
