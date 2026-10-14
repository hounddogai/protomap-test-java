package com.acme.finance.regreport.template.summary;

/** One step of the template summary calculation. */
public interface TemplateSummaryStep {
    String describe();

    double adjust(TemplateSummary item, double value);
}
