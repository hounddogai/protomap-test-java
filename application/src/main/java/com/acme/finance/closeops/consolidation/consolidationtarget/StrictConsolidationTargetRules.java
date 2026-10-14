package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;

public final class StrictConsolidationTargetRules {
    private StrictConsolidationTargetRules() {}

    public static StrictConsolidationTargetValidator defaultStrictConsolidationTargetValidator() {
        return new StrictConsolidationTargetValidator(
                new ArrayList<>(List.of(
                        new StrictConsolidationTargetNameLengthRule(32),
                        new StrictConsolidationTargetCodeLengthRule(32),
                        new StrictConsolidationTargetRequiredContactEmailRule("strict consolidation target needs an entry"),
                        new StrictConsolidationTargetAttemptsRangeRule(64, 255))));
    }
}
