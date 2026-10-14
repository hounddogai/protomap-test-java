package com.acme.finance.regreport.template.exception;

/** One step of the regional template digest calculation. */
public interface RegionalTemplateDigestFactor {
    String describe();

    double adjust(RegionalTemplateDigest item, double value);
}
