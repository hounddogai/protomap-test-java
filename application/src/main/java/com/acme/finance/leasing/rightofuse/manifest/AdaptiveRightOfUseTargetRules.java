package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRightOfUseTargetRules {
    private AdaptiveRightOfUseTargetRules() {}

    public static AdaptiveRightOfUseTargetValidator defaultAdaptiveRightOfUseTargetValidator() {
        return new AdaptiveRightOfUseTargetValidator(
                new ArrayList<>(List.of(
                        new AdaptiveRightOfUseTargetPhoneLengthRule(16),
                        new AdaptiveRightOfUseTargetCodePrefixRule("REF"),
                        new AdaptiveRightOfUseTargetRequiredSummaryRule("adaptive right of use target needs a value"),
                        new AdaptiveRightOfUseTargetRequiredCodeRule("adaptive right of use target needs an entry"))));
    }
}
