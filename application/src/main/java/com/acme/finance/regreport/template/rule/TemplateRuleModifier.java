package com.acme.finance.regreport.template.rule;

/** One step of the template rule calculation. */
public interface TemplateRuleModifier {
    String describe();

    double adjust(TemplateRule item, double value);
}
