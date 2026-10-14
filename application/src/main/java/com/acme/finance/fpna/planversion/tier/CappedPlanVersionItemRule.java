package com.acme.finance.fpna.planversion.tier;

import java.util.List;

/** A rule a capped plan version item must pass. Check returns its problems, or none. */
public interface CappedPlanVersionItemRule {
    List<String> check(CappedPlanVersionItem item);
}
