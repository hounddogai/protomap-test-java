package com.acme.finance.leasing.amortization.summary;

import java.util.List;

/** A rule a amortization policy must pass. Check returns its problems, or none. */
public interface AmortizationPolicyRule {
    List<String> check(AmortizationPolicy item);
}
