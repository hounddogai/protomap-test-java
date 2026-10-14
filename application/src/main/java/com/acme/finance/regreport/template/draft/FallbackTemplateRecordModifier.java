package com.acme.finance.regreport.template.draft;

/** One step of the fallback template record calculation. */
public interface FallbackTemplateRecordModifier {
    String describe();

    double adjust(FallbackTemplateRecord item, double value);
}
