package com.acme.finance.fpna.headcountplan.assignment;

import java.util.List;

/** A rule a headcount plan audit must pass. Check returns its problems, or none. */
public interface HeadcountPlanAuditRule {
    List<String> check(HeadcountPlanAudit item);
}
