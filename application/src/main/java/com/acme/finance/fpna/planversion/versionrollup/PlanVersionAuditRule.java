package com.acme.finance.fpna.planversion.versionrollup;

import java.util.List;

/** A rule a plan version audit must pass. Check returns its problems, or none. */
public interface PlanVersionAuditRule {
    List<String> check(PlanVersionAudit item);
}
