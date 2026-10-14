package com.acme.finance.fpna.headcountplan.preference;

import java.util.List;

/** A rule a headcount plan batch must pass. Check returns its problems, or none. */
public interface HeadcountPlanBatchRule {
    List<String> check(HeadcountPlanBatch item);
}
