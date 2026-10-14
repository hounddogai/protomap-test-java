package com.acme.finance.fpna.planversion.request;

import java.util.List;

/** A rule a plan version request must pass. Check returns its problems, or none. */
public interface PlanVersionRequestRule {
    List<String> check(PlanVersionRequest item);
}
