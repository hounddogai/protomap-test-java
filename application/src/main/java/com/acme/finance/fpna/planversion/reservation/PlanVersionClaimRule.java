package com.acme.finance.fpna.planversion.reservation;

import java.util.List;

/** A rule a plan version claim must pass. Check returns its problems, or none. */
public interface PlanVersionClaimRule {
    List<String> check(PlanVersionClaim item);
}
