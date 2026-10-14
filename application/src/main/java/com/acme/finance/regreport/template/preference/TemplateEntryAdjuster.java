package com.acme.finance.regreport.template.preference;

/** One step of the template entry calculation. */
public interface TemplateEntryAdjuster {
    String describe();

    double adjust(TemplateEntry item, double value);
}
