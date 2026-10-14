package com.acme.finance.fpna.variance.variancemanifest;

import java.util.List;

/** A rule a variance schedule must pass. Check returns its problems, or none. */
public interface VarianceScheduleRule {
    List<String> check(VarianceSchedule item);
}
