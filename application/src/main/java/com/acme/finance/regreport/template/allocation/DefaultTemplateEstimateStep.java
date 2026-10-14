package com.acme.finance.regreport.template.allocation;

/** One step of the default template estimate calculation. */
public interface DefaultTemplateEstimateStep {
    String describe();

    double adjust(DefaultTemplateEstimate item, double value);
}
