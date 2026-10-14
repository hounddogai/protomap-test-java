package com.acme.finance.leasing.amortization.group;

import java.util.List;

/** A rule a amortization tier must pass. Check returns its problems, or none. */
public interface AmortizationTierRule {
    List<String> check(AmortizationTier item);
}
