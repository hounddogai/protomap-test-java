package com.acme.finance.fpna.planversion.baseline;

import java.util.List;

/** A rule a plan version group must pass. Check returns its problems, or none. */
public interface PlanVersionGroupRule {
    List<String> check(PlanVersionGroup item);
}
