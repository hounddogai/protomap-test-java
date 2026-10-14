package com.acme.finance.fpna.headcountplan.bundle;

import java.util.List;

/** A rule a lenient headcount plan bundle must pass. Check returns its problems, or none. */
public interface LenientHeadcountPlanBundleRule {
    List<String> check(LenientHeadcountPlanBundle item);
}
