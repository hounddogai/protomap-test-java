package com.acme.finance.regreport.template.summary;

/** One step of the template override calculation. */
public interface TemplateOverrideStep {
    String describe();

    double adjust(TemplateOverride item, double value);
}
