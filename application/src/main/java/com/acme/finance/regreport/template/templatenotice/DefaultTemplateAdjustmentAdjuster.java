package com.acme.finance.regreport.template.templatenotice;

/** One step of the default template adjustment calculation. */
public interface DefaultTemplateAdjustmentAdjuster {
    String describe();

    double adjust(DefaultTemplateAdjustment item, double value);
}
