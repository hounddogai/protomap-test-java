package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public final class TieredTaxReturnPolicyRules {
    private TieredTaxReturnPolicyRules() {}

    public static TieredTaxReturnPolicyValidator defaultTieredTaxReturnPolicyValidator() {
        return new TieredTaxReturnPolicyValidator(
                new ArrayList<>(List.of(
                        new TieredTaxReturnPolicyCodeLengthRule(3600),
                        new TieredTaxReturnPolicyLimitRangeRule(32, 32),
                        new TieredTaxReturnPolicyCodePrefixRule("X"),
                        new TieredTaxReturnPolicyEndsAtRangeRule(32, 1000))));
    }
}
