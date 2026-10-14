package com.acme.finance.leasing.rightofuse.manifest;

import java.util.List;

/** A rule a right of use baseline must pass. Check returns its problems, or none. */
public interface RightOfUseBaselineRule {
    List<String> check(RightOfUseBaseline item);
}
