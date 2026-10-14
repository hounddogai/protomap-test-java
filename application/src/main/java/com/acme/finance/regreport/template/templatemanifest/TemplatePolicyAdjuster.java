package com.acme.finance.regreport.template.templatemanifest;

/** One step of the template policy calculation. */
public interface TemplatePolicyAdjuster {
    String describe();

    double adjust(TemplatePolicy item, double value);
}
