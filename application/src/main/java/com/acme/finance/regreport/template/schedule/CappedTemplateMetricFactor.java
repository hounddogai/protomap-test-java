package com.acme.finance.regreport.template.schedule;

/** One step of the capped template metric calculation. */
public interface CappedTemplateMetricFactor {
    String describe();

    double adjust(CappedTemplateMetric item, double value);
}
