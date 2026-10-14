package com.acme.finance.fpna.planversion.versionallocation;

import java.util.List;

/** A rule a tiered plan version notice must pass. Check returns its problems, or none. */
public interface TieredPlanVersionNoticeRule {
    List<String> check(TieredPlanVersionNotice item);
}
