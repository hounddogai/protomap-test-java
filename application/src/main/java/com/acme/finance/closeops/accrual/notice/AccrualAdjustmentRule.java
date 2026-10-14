package com.acme.finance.closeops.accrual.notice;

import java.util.List;

/** A rule a accrual adjustment must pass. Check returns its problems, or none. */
public interface AccrualAdjustmentRule {
    List<String> check(AccrualAdjustment item);
}
