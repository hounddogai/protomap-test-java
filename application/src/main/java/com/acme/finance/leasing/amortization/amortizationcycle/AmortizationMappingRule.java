package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.List;

/** A rule a amortization mapping must pass. Check returns its problems, or none. */
public interface AmortizationMappingRule {
    List<String> check(AmortizationMapping item);
}
