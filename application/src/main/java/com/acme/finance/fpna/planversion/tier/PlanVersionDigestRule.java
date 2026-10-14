package com.acme.finance.fpna.planversion.tier;

import java.util.List;

/** A rule a plan version digest must pass. Check returns its problems, or none. */
public interface PlanVersionDigestRule {
    List<String> check(PlanVersionDigest item);
}
