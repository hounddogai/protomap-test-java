package com.acme.finance.fpna.headcountplan.manifest;

/** One step of the headcount plan manifest calculation. */
public interface HeadcountPlanManifestModifier {
    String describe();

    double adjust(HeadcountPlanManifest item, double value);
}
