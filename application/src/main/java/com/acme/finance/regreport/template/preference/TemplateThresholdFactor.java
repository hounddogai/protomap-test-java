package com.acme.finance.regreport.template.preference;

/** One step of the template threshold calculation. */
public interface TemplateThresholdFactor {
    String describe();

    double adjust(TemplateThreshold item, double value);
}
