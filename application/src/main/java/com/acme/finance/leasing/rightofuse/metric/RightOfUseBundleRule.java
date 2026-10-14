package com.acme.finance.leasing.rightofuse.metric;

import java.util.List;

/** A rule a right of use bundle must pass. Check returns its problems, or none. */
public interface RightOfUseBundleRule {
    List<String> check(RightOfUseBundle item);
}
