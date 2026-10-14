package com.acme.finance.closeops.elimination.segment;

/** One step of the elimination bundle calculation. */
public interface EliminationBundleModifier {
    String describe();

    double adjust(EliminationBundle item, double value);
}
