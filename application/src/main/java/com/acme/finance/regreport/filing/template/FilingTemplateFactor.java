package com.acme.finance.regreport.filing.template;

/** One step of the filing template calculation. */
public interface FilingTemplateFactor {
    String describe();

    double adjust(FilingTemplate item, double value);
}
