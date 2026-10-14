package com.acme.finance.fpna.planversion.threshold;

import java.util.List;

/** A rule a plan version notice must pass. Check returns its problems, or none. */
public interface PlanVersionNoticeRule {
    List<String> check(PlanVersionNotice item);
}
