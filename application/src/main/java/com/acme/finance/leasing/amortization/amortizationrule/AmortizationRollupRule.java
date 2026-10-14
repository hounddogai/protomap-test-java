package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.List;

/** A rule a amortization rollup must pass. Check returns its problems, or none. */
public interface AmortizationRollupRule {
    List<String> check(AmortizationRollup item);
}
