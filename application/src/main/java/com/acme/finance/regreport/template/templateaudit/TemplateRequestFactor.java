package com.acme.finance.regreport.template.templateaudit;

/** One step of the template request calculation. */
public interface TemplateRequestFactor {
    String describe();

    double adjust(TemplateRequest item, double value);
}
