package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.List;

/** A rule a scheduled cash position agreement must pass. Check returns its problems, or none. */
public interface ScheduledCashPositionAgreementRule {
    List<String> check(ScheduledCashPositionAgreement item);
}
