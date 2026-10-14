package com.acme.finance.leasing.rightofuse.userollup;

import java.util.List;

/** A rule a global right of use request must pass. Check returns its problems, or none. */
public interface GlobalRightOfUseRequestRule {
    List<String> check(GlobalRightOfUseRequest item);
}
