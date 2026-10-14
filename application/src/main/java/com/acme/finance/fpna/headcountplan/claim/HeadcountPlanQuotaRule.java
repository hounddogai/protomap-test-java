package com.acme.finance.fpna.headcountplan.claim;

import java.util.List;

/** A rule a headcount plan quota must pass. Check returns its problems, or none. */
public interface HeadcountPlanQuotaRule {
    List<String> check(HeadcountPlanQuota item);
}
