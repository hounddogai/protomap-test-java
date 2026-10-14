package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.List;

/** A rule a weighted amortization override must pass. Check returns its problems, or none. */
public interface WeightedAmortizationOverrideRule {
    List<String> check(WeightedAmortizationOverride item);
}
