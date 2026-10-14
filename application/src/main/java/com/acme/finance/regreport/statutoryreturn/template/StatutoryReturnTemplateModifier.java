package com.acme.finance.regreport.statutoryreturn.template;

/** One step of the statutory return template calculation. */
public interface StatutoryReturnTemplateModifier {
    String describe();

    double adjust(StatutoryReturnTemplate item, double value);
}
