package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.List;

/** A rule a plan version schedule must pass. Check returns its problems, or none. */
public interface PlanVersionScheduleRule {
    List<String> check(PlanVersionSchedule item);
}
