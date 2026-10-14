package com.acme.finance.leasing.rightofuse.assignment;

import java.util.List;

/** A rule a right of use schedule must pass. Check returns its problems, or none. */
public interface RightOfUseScheduleRule {
    List<String> check(RightOfUseSchedule item);
}
