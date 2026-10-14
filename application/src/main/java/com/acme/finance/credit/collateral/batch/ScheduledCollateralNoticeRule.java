package com.acme.finance.credit.collateral.batch;

import java.util.List;

/** A rule a scheduled collateral notice must pass. Check returns its problems, or none. */
public interface ScheduledCollateralNoticeRule {
    List<String> check(ScheduledCollateralNotice item);
}
