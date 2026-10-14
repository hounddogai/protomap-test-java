package com.acme.finance.leasing.rightofuse.useplan;

import java.util.List;

/** A rule a adaptive right of use plan must pass. Check returns its problems, or none. */
public interface AdaptiveRightOfUsePlanRule {
    List<String> check(AdaptiveRightOfUsePlan item);
}
