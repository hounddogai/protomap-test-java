package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineTargetRules {
    private CreditLineTargetRules() {}

    public static CreditLineTargetValidator defaultCreditLineTargetValidator() {
        return new CreditLineTargetValidator(
                new ArrayList<>(List.of(
                        new CreditLineTargetRequiredChannelRule("credit line target needs an entry"),
                        new CreditLineTargetAllowedCodeRule(new ArrayList<>(List.of("legacy", "seasonal"))),
                        new CreditLineTargetRequiredTitleRule("credit line target needs this field"),
                        new CreditLineTargetCodePrefixRule("OPS"),
                        new CreditLineTargetRequiredContactEmailRule("credit line target needs a value"))));
    }
}
