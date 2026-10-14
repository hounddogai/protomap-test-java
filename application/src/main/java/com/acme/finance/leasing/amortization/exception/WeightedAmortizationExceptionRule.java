package com.acme.finance.leasing.amortization.exception;

import java.util.List;

/** A rule a weighted amortization exception must pass. Check returns its problems, or none. */
public interface WeightedAmortizationExceptionRule {
    List<String> check(WeightedAmortizationException item);
}
