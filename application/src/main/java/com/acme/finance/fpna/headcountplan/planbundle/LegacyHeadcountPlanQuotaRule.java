package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.List;

/** A rule a legacy headcount plan quota must pass. Check returns its problems, or none. */
public interface LegacyHeadcountPlanQuotaRule {
    List<String> check(LegacyHeadcountPlanQuota item);
}
