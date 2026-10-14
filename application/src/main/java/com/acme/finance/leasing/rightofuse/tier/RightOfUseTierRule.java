package com.acme.finance.leasing.rightofuse.tier;

import java.util.List;

/** A rule a right of use tier must pass. Check returns its problems, or none. */
public interface RightOfUseTierRule {
    List<String> check(RightOfUseTier item);
}
