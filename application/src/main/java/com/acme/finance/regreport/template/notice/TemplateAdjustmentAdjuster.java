package com.acme.finance.regreport.template.notice;

/** One step of the template adjustment calculation. */
public interface TemplateAdjustmentAdjuster {
    String describe();

    double adjust(TemplateAdjustment item, double value);
}
