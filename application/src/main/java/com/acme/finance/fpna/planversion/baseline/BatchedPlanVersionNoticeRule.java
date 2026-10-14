package com.acme.finance.fpna.planversion.baseline;

import java.util.List;

/** A rule a batched plan version notice must pass. Check returns its problems, or none. */
public interface BatchedPlanVersionNoticeRule {
    List<String> check(BatchedPlanVersionNotice item);
}
