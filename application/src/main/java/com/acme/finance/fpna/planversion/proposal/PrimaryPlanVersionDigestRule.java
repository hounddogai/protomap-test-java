package com.acme.finance.fpna.planversion.proposal;

import java.util.List;

/** A rule a primary plan version digest must pass. Check returns its problems, or none. */
public interface PrimaryPlanVersionDigestRule {
    List<String> check(PrimaryPlanVersionDigest item);
}
