package com.acme.finance.leasing.amortization.variance;

import java.util.List;

/** A rule a amortization allocation must pass. Check returns its problems, or none. */
public interface AmortizationAllocationRule {
    List<String> check(AmortizationAllocation item);
}
