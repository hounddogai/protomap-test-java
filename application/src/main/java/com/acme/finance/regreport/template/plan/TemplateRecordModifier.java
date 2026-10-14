package com.acme.finance.regreport.template.plan;

/** One step of the template record calculation. */
public interface TemplateRecordModifier {
    String describe();

    double adjust(TemplateRecord item, double value);
}
