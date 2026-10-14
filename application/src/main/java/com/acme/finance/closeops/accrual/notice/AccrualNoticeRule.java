package com.acme.finance.closeops.accrual.notice;

import java.util.List;

/** A rule a accrual notice must pass. Check returns its problems, or none. */
public interface AccrualNoticeRule {
    List<String> check(AccrualNotice item);
}
