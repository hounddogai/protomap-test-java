package com.acme.finance.fpna.planversion.versionrollup;

/** One step of the plan version audit calculation. */
public interface PlanVersionAuditFactor {
    String describe();

    double adjust(PlanVersionAudit item, double value);
}
