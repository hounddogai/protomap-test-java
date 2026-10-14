package com.acme.finance.regreport.template.schedule;

/** One step of the template metric calculation. */
public interface TemplateMetricStep {
    String describe();

    double adjust(TemplateMetric item, double value);
}
