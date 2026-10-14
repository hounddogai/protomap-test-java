package com.acme.finance.taxops.filing.segment;

import java.util.List;

/** A rule a scheduled filing notice must pass. Check returns its problems, or none. */
public interface ScheduledFilingNoticeRule {
    List<String> check(ScheduledFilingNotice item);
}
