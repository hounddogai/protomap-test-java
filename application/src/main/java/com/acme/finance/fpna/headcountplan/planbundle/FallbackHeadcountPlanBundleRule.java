package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.List;

/** A rule a fallback headcount plan bundle must pass. Check returns its problems, or none. */
public interface FallbackHeadcountPlanBundleRule {
    List<String> check(FallbackHeadcountPlanBundle item);
}
