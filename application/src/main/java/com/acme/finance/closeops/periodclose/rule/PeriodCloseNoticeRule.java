package com.acme.finance.closeops.periodclose.rule;

import java.util.List;

/** A rule a period close notice must pass. Check returns its problems, or none. */
public interface PeriodCloseNoticeRule {
    List<String> check(PeriodCloseNotice item);
}
