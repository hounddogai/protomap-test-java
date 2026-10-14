package com.acme.finance.leasing.amortization.baseline;

import java.util.List;

/** A rule a amortization adjustment must pass. Check returns its problems, or none. */
public interface AmortizationAdjustmentRule {
    List<String> check(AmortizationAdjustment item);
}
