package com.acme.finance.leasing.rightofuse.exception;

import java.util.List;

/** A rule a scheduled right of use request must pass. Check returns its problems, or none. */
public interface ScheduledRightOfUseRequestRule {
    List<String> check(ScheduledRightOfUseRequest item);
}
