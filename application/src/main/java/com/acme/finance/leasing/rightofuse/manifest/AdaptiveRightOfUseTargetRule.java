package com.acme.finance.leasing.rightofuse.manifest;

import java.util.List;

/** A rule a adaptive right of use target must pass. Check returns its problems, or none. */
public interface AdaptiveRightOfUseTargetRule {
    List<String> check(AdaptiveRightOfUseTarget item);
}
