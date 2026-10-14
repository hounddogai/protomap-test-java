package com.acme.finance.leasing.rightofuse.userollup;

import java.util.List;

/** A rule a right of use score must pass. Check returns its problems, or none. */
public interface RightOfUseScoreRule {
    List<String> check(RightOfUseScore item);
}
