package com.acme.finance.regreport.template.profile;

/** One step of the template rollup calculation. */
public interface TemplateRollupModifier {
    String describe();

    double adjust(TemplateRollup item, double value);
}
