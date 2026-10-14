package com.acme.finance.leasing.amortization.rule;

import java.util.List;

/** A rule a fallback amortization mapping must pass. Check returns its problems, or none. */
public interface FallbackAmortizationMappingRule {
    List<String> check(FallbackAmortizationMapping item);
}
