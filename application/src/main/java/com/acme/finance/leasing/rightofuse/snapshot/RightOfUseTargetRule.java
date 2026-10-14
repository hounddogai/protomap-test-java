package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.List;

/** A rule a right of use target must pass. Check returns its problems, or none. */
public interface RightOfUseTargetRule {
    List<String> check(RightOfUseTarget item);
}
