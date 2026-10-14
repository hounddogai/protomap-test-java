package com.acme.finance.taxops.taxreturn.template;

/** One step of the tax return template calculation. */
public interface TaxReturnTemplateModifier {
    String describe();

    double adjust(TaxReturnTemplate item, double value);
}
