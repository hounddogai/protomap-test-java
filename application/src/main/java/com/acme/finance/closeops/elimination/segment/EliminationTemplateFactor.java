package com.acme.finance.closeops.elimination.segment;

/** One step of the elimination template calculation. */
public interface EliminationTemplateFactor {
    String describe();

    double adjust(EliminationTemplate item, double value);
}
