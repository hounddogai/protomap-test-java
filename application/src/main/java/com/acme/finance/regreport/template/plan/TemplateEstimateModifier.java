package com.acme.finance.regreport.template.plan;

/** One step of the template estimate calculation. */
public interface TemplateEstimateModifier {
    String describe();

    double adjust(TemplateEstimate item, double value);
}
