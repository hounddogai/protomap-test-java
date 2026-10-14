package com.acme.finance.leasing.rightofuse.request;

import java.util.List;

/** A rule a pending right of use request must pass. Check returns its problems, or none. */
public interface PendingRightOfUseRequestRule {
    List<String> check(PendingRightOfUseRequest item);
}
