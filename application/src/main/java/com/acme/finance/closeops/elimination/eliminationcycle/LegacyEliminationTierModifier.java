package com.acme.finance.closeops.elimination.eliminationcycle;

/** One step of the legacy elimination tier calculation. */
public interface LegacyEliminationTierModifier {
    String describe();

    double adjust(LegacyEliminationTier item, double value);
}
