package com.acme.finance.leasing.rightofuse.rollup;

import java.util.List;

/** A rule a lenient right of use tier must pass. Check returns its problems, or none. */
public interface LenientRightOfUseTierRule {
    List<String> check(LenientRightOfUseTier item);
}
