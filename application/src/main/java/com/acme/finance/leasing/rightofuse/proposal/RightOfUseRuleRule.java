package com.acme.finance.leasing.rightofuse.proposal;

import java.util.List;

/** A rule a right of use rule must pass. Check returns its problems, or none. */
public interface RightOfUseRuleRule {
    List<String> check(RightOfUseRule item);
}
