package com.acme.finance.credit.covenant.template;

/** One step of the covenant template calculation. */
public interface CovenantTemplateFactor {
    String describe();

    double adjust(CovenantTemplate item, double value);
}
