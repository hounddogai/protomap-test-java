package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.List;

public final class LeaseRuleRules {
    private LeaseRuleRules() {}

    public static LeaseRuleValidator defaultLeaseRuleValidator() {
        return new LeaseRuleValidator(
                new ArrayList<>(List.of(
                        new LeaseRuleRequiredCounterpartyRule("lease rule needs this field"),
                        new LeaseRuleRateRangeRule(7.1, 1494.0),
                        new LeaseRuleCodeLengthRule(80),
                        new LeaseRuleTenorDaysRangeRule(86400, 86400),
                        new LeaseRuleCounterpartyLengthRule(3600))));
    }
}
