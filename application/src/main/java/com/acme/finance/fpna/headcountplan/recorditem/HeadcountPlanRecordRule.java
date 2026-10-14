package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.List;

/** A rule a headcount plan record must pass. Check returns its problems, or none. */
public interface HeadcountPlanRecordRule {
    List<String> check(HeadcountPlanRecord item);
}
