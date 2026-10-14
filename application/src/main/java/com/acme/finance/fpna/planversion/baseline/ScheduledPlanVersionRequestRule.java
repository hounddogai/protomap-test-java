package com.acme.finance.fpna.planversion.baseline;

import java.util.List;

/** A rule a scheduled plan version request must pass. Check returns its problems, or none. */
public interface ScheduledPlanVersionRequestRule {
    List<String> check(ScheduledPlanVersionRequest item);
}
