package com.acme.finance.taxops.withholding.estimate;

import java.util.List;

/** A rule a scheduled withholding notice must pass. Check returns its problems, or none. */
public interface ScheduledWithholdingNoticeRule {
    List<String> check(ScheduledWithholdingNotice item);
}
