package com.acme.finance.leasing.rightofuse.plan;

import java.util.List;

/** A rule a capped right of use plan must pass. Check returns its problems, or none. */
public interface CappedRightOfUsePlanRule {
    List<String> check(CappedRightOfUsePlan item);
}
