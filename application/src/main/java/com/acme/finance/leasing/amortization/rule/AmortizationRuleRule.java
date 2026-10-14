package com.acme.finance.leasing.amortization.rule;

import java.util.List;

/** A rule a amortization rule must pass. Check returns its problems, or none. */
public interface AmortizationRuleRule {
    List<String> check(AmortizationRule item);
}
