package com.acme.finance.regreport.template.templateaudit;

/** One step of the template baseline calculation. */
public interface TemplateBaselineStep {
    String describe();

    double adjust(TemplateBaseline item, double value);
}
