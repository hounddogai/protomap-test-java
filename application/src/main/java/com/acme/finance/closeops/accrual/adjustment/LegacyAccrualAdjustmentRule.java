package com.acme.finance.closeops.accrual.adjustment;

import java.util.List;

/** A rule a legacy accrual adjustment must pass. Check returns its problems, or none. */
public interface LegacyAccrualAdjustmentRule {
    List<String> check(LegacyAccrualAdjustment item);
}
