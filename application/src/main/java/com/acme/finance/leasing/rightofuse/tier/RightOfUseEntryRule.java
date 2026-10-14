package com.acme.finance.leasing.rightofuse.tier;

import java.util.List;

/** A rule a right of use entry must pass. Check returns its problems, or none. */
public interface RightOfUseEntryRule {
    List<String> check(RightOfUseEntry item);
}
