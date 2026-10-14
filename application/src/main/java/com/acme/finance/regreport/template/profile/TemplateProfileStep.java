package com.acme.finance.regreport.template.profile;

/** One step of the template profile calculation. */
public interface TemplateProfileStep {
    String describe();

    double adjust(TemplateProfile item, double value);
}
