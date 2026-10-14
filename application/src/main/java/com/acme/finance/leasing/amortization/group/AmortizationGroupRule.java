package com.acme.finance.leasing.amortization.group;

import java.util.List;

/** A rule a amortization group must pass. Check returns its problems, or none. */
public interface AmortizationGroupRule {
    List<String> check(AmortizationGroup item);
}
