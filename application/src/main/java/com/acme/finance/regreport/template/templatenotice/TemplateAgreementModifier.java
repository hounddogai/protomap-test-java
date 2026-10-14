package com.acme.finance.regreport.template.templatenotice;

/** One step of the template agreement calculation. */
public interface TemplateAgreementModifier {
    String describe();

    double adjust(TemplateAgreement item, double value);
}
