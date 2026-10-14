package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.List;

/** A rule a adaptive amortization adjustment must pass. Check returns its problems, or none. */
public interface AdaptiveAmortizationAdjustmentRule {
    List<String> check(AdaptiveAmortizationAdjustment item);
}
