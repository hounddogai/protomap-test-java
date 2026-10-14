package com.acme.finance.regreport.template.schedule;

/** One step of the default template metric calculation. */
public interface DefaultTemplateMetricStep {
    String describe();

    double adjust(DefaultTemplateMetric item, double value);
}
