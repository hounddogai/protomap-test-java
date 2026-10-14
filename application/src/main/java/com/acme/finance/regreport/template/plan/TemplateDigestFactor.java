package com.acme.finance.regreport.template.plan;

/** One step of the template digest calculation. */
public interface TemplateDigestFactor {
    String describe();

    double adjust(TemplateDigest item, double value);
}
