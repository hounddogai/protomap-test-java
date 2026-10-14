package com.acme.finance.revrec.deferral.audit;

/** One step of the tiered deferral snapshot calculation. */
public interface TieredDeferralSnapshotModifier {
    String describe();

    double adjust(TieredDeferralSnapshot item, double value);
}
