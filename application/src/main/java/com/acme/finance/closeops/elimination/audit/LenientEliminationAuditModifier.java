package com.acme.finance.closeops.elimination.audit;

/** One step of the lenient elimination audit calculation. */
public interface LenientEliminationAuditModifier {
    String describe();

    double adjust(LenientEliminationAudit item, double value);
}
