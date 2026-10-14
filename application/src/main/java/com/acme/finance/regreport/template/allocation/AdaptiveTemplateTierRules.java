package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveTemplateTierRules {
    private AdaptiveTemplateTierRules() {}

    public static AdaptiveTemplateTierValidator defaultAdaptiveTemplateTierValidator() {
        return new AdaptiveTemplateTierValidator(
                new ArrayList<>(List.of(
                        new AdaptiveTemplateTierQuantityRangeRule(32, 64),
                        new AdaptiveTemplateTierCounterpartyLengthRule(32),
                        new AdaptiveTemplateTierRequiredCounterpartyRule("adaptive template tier needs an entry"))));
    }
}
