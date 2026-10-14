package com.acme.finance.fpna.planversion.adjustment;

import java.util.List;

/** A rule a legacy plan version notice must pass. Check returns its problems, or none. */
public interface LegacyPlanVersionNoticeRule {
    List<String> check(LegacyPlanVersionNotice item);
}
