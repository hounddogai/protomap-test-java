package com.acme.finance.taxops.withholding.checkpoint;

import java.util.List;

/** A rule a withholding schedule must pass. Check returns its problems, or none. */
public interface WithholdingScheduleRule {
    List<String> check(WithholdingSchedule item);
}
