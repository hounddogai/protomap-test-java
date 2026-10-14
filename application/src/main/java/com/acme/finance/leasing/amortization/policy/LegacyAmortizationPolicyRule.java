package com.acme.finance.leasing.amortization.policy;

import java.util.List;

/** A rule a legacy amortization policy must pass. Check returns its problems, or none. */
public interface LegacyAmortizationPolicyRule {
    List<String> check(LegacyAmortizationPolicy item);
}
