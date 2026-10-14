package com.acme.finance.leasing.rightofuse.tier;

import java.util.List;

/** A rule a right of use override must pass. Check returns its problems, or none. */
public interface RightOfUseOverrideRule {
    List<String> check(RightOfUseOverride item);
}
