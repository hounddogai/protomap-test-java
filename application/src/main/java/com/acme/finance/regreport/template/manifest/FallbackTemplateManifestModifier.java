package com.acme.finance.regreport.template.manifest;

/** One step of the fallback template manifest calculation. */
public interface FallbackTemplateManifestModifier {
    String describe();

    double adjust(FallbackTemplateManifest item, double value);
}
