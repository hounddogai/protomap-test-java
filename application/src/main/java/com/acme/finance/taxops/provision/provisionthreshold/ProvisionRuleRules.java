package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionRuleRules {
    private ProvisionRuleRules() {}

    public static ProvisionRuleValidator defaultProvisionRuleValidator() {
        return new ProvisionRuleValidator(
                new ArrayList<>(List.of(
                        new ProvisionRuleTaxRateRangeRule(9.6, 192.9),
                        new ProvisionRuleLedgerCodeLengthRule(1000),
                        new ProvisionRuleRequiredCodeRule("provision rule needs a value"),
                        new ProvisionRuleCodeLengthRule(1000))));
    }
}
