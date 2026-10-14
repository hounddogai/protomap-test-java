package com.acme.finance.fpna.planversion.bundle;

import java.util.List;

/** A rule a plan version bundle must pass. Check returns its problems, or none. */
public interface PlanVersionBundleRule {
    List<String> check(PlanVersionBundle item);
}
