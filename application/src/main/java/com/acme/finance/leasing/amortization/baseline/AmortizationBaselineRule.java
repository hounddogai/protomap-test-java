package com.acme.finance.leasing.amortization.baseline;

import java.util.List;

/** A rule a amortization baseline must pass. Check returns its problems, or none. */
public interface AmortizationBaselineRule {
    List<String> check(AmortizationBaseline item);
}
