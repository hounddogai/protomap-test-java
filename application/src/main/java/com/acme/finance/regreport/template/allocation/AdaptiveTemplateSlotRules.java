package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveTemplateSlotRules {
    private AdaptiveTemplateSlotRules() {}

    public static AdaptiveTemplateSlotValidator defaultAdaptiveTemplateSlotValidator() {
        return new AdaptiveTemplateSlotValidator(
                new ArrayList<>(List.of(
                        new AdaptiveTemplateSlotThresholdRangeRule(6.3, 2818.3),
                        new AdaptiveTemplateSlotAttemptsRangeRule(1000, 3600),
                        new AdaptiveTemplateSlotNameLengthRule(16),
                        new AdaptiveTemplateSlotRequiredNameRule("adaptive template slot needs this field"))));
    }
}
