package com.acme.finance.leasing.rightofuse.proposal;

import java.util.List;

/** A rule a right of use mapping must pass. Check returns its problems, or none. */
public interface RightOfUseMappingRule {
    List<String> check(RightOfUseMapping item);
}
