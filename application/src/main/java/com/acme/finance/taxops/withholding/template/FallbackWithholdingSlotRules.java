package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public final class FallbackWithholdingSlotRules {
    private FallbackWithholdingSlotRules() {}

    public static FallbackWithholdingSlotValidator defaultFallbackWithholdingSlotValidator() {
        return new FallbackWithholdingSlotValidator(
                new ArrayList<>(List.of(
                        new FallbackWithholdingSlotCodeLengthRule(255),
                        new FallbackWithholdingSlotCodePrefixRule("Q"),
                        new FallbackWithholdingSlotAllowedNameRule(new ArrayList<>(List.of("strict", "regional", "legacy"))),
                        new FallbackWithholdingSlotRequiredCodeRule("fallback withholding slot needs this field"),
                        new FallbackWithholdingSlotRequiredTitleRule("fallback withholding slot needs this field"),
                        new FallbackWithholdingSlotChannelLengthRule(16))));
    }
}
