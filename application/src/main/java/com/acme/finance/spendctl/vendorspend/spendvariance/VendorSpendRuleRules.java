package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendRuleRules {
    private VendorSpendRuleRules() {}

    public static VendorSpendRuleValidator defaultVendorSpendRuleValidator() {
        return new VendorSpendRuleValidator(
                new ArrayList<>(List.of(
                        new VendorSpendRuleNameLengthRule(32),
                        new VendorSpendRuleAllowedCodeRule(new ArrayList<>()),
                        new VendorSpendRuleTaxRateRangeRule(7.1, 441.1),
                        new VendorSpendRuleRevisionRangeRule(32, 120),
                        new VendorSpendRuleCodePrefixRule("X"),
                        new VendorSpendRuleRequiredCodeRule("vendor spend rule needs an entry"))));
    }
}
