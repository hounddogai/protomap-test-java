package com.acme.finance.closeops.elimination.eliminationpolicy;

/** One step of the elimination audit calculation. */
public interface EliminationAuditFactor {
    String describe();

    double adjust(EliminationAudit item, double value);
}
