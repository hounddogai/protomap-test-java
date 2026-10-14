package com.acme.finance.leasing.rightofuse.tier;

import java.util.List;

/** A rule a right of use request must pass. Check returns its problems, or none. */
public interface RightOfUseRequestRule {
    List<String> check(RightOfUseRequest item);
}
