package com.acme.finance.fpna.planversion.reservation;

import java.util.List;

/** A rule a plan version window must pass. Check returns its problems, or none. */
public interface PlanVersionWindowRule {
    List<String> check(PlanVersionWindow item);
}
