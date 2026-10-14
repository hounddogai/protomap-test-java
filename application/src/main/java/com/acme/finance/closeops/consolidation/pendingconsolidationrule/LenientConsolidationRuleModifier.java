package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

/** One step of the lenient consolidation rule calculation. */
public interface LenientConsolidationRuleModifier {
    String describe();

    double adjust(LenientConsolidationRule item, double value);
}
