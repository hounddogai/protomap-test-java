package com.acme.finance.leasing.amortization.rule;

import java.util.List;

/** A rule a amortization bundle must pass. Check returns its problems, or none. */
public interface AmortizationBundleRule {
    List<String> check(AmortizationBundle item);
}
