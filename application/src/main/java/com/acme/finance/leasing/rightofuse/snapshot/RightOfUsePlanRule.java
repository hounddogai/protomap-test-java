package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.List;

/** A rule a right of use plan must pass. Check returns its problems, or none. */
public interface RightOfUsePlanRule {
    List<String> check(RightOfUsePlan item);
}
