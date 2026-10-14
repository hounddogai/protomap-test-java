package com.acme.finance.fpna.planversion.request;

import java.util.List;

/** A rule a manual plan version bundle must pass. Check returns its problems, or none. */
public interface ManualPlanVersionBundleRule {
    List<String> check(ManualPlanVersionBundle item);
}
