package com.acme.finance.closeops.accrual.milestone;

import java.util.List;

/** A rule a legacy accrual notice must pass. Check returns its problems, or none. */
public interface LegacyAccrualNoticeRule {
    List<String> check(LegacyAccrualNotice item);
}
