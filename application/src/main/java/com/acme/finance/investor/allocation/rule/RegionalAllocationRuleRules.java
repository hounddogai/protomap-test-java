package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAllocationRuleRules {
    private RegionalAllocationRuleRules() {}

    public static RegionalAllocationRuleValidator defaultRegionalAllocationRuleValidator() {
        return new RegionalAllocationRuleValidator(
                new ArrayList<>(List.of(
                        new RegionalAllocationRuleTimezoneLengthRule(32),
                        new RegionalAllocationRuleNameLengthRule(16),
                        new RegionalAllocationRuleRequiredPhoneRule("regional allocation rule needs a value"),
                        new RegionalAllocationRulePhoneLengthRule(86400))));
    }
}
