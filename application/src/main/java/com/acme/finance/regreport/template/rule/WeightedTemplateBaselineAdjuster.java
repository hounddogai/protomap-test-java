package com.acme.finance.regreport.template.rule;

/** One step of the weighted template baseline calculation. */
public interface WeightedTemplateBaselineAdjuster {
    String describe();

    double adjust(WeightedTemplateBaseline item, double value);
}
