package com.acme.finance.regreport.template.audit;

/** One step of the template mapping calculation. */
public interface TemplateMappingModifier {
    String describe();

    double adjust(TemplateMapping item, double value);
}
