package com.acme.finance.leasing.amortization.summary;

import java.util.List;

/** A rule a pending amortization adjustment must pass. Check returns its problems, or none. */
public interface PendingAmortizationAdjustmentRule {
    List<String> check(PendingAmortizationAdjustment item);
}
