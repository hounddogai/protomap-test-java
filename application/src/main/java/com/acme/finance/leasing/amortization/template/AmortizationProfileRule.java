package com.acme.finance.leasing.amortization.template;

import java.util.List;

/** A rule a amortization profile must pass. Check returns its problems, or none. */
public interface AmortizationProfileRule {
    List<String> check(AmortizationProfile item);
}
