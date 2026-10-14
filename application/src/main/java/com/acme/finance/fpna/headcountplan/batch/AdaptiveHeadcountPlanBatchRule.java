package com.acme.finance.fpna.headcountplan.batch;

import java.util.List;

/** A rule a adaptive headcount plan batch must pass. Check returns its problems, or none. */
public interface AdaptiveHeadcountPlanBatchRule {
    List<String> check(AdaptiveHeadcountPlanBatch item);
}
