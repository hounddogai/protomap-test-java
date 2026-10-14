package com.acme.finance.leasing.rightofuse.plan;

import java.util.List;

/** A rule a primary right of use override must pass. Check returns its problems, or none. */
public interface PrimaryRightOfUseOverrideRule {
    List<String> check(PrimaryRightOfUseOverride item);
}
