package com.acme.finance.revrec.deferral.overrideitem;

/** One step of the capped deferral record calculation. */
public interface CappedDeferralRecordModifier {
    String describe();

    double adjust(CappedDeferralRecord item, double value);
}
