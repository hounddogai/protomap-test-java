package com.acme.finance.fpna.headcountplan.planbundle;

/** One step of the batched headcount plan manifest calculation. */
public interface BatchedHeadcountPlanManifestModifier {
    String describe();

    double adjust(BatchedHeadcountPlanManifest item, double value);
}
