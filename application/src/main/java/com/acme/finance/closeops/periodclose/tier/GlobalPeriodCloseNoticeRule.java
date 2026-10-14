package com.acme.finance.closeops.periodclose.tier;

import java.util.List;

/** A rule a global period close notice must pass. Check returns its problems, or none. */
public interface GlobalPeriodCloseNoticeRule {
    List<String> check(GlobalPeriodCloseNotice item);
}
