package com.acme.finance.fpna.planversion.recorditem;

import java.util.List;

/** A rule a plan version record must pass. Check returns its problems, or none. */
public interface PlanVersionRecordRule {
    List<String> check(PlanVersionRecord item);
}
