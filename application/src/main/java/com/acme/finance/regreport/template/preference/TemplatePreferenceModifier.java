package com.acme.finance.regreport.template.preference;

/** One step of the template preference calculation. */
public interface TemplatePreferenceModifier {
    String describe();

    double adjust(TemplatePreference item, double value);
}
