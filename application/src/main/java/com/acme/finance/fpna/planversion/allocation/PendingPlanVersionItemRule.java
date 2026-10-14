package com.acme.finance.fpna.planversion.allocation;

import java.util.List;

/** A rule a pending plan version item must pass. Check returns its problems, or none. */
public interface PendingPlanVersionItemRule {
    List<String> check(PendingPlanVersionItem item);
}
