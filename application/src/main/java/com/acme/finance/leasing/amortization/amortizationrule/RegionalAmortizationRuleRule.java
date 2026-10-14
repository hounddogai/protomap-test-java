package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.List;

/** A rule a regional amortization rule must pass. Check returns its problems, or none. */
public interface RegionalAmortizationRuleRule {
    List<String> check(RegionalAmortizationRule item);
}
