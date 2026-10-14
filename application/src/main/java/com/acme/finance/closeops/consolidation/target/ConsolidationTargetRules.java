package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationTargetRules {
    private ConsolidationTargetRules() {}

    public static ConsolidationTargetValidator defaultConsolidationTargetValidator() {
        return new ConsolidationTargetValidator(
                new ArrayList<>(List.of(
                        new ConsolidationTargetExternalRefLengthRule(86400),
                        new ConsolidationTargetCodeLengthRule(86400),
                        new ConsolidationTargetAllowedCodeRule(new ArrayList<>()),
                        new ConsolidationTargetRequiredDescriptionRule("consolidation target needs an entry"),
                        new ConsolidationTargetDescriptionLengthRule(64),
                        new ConsolidationTargetRequiredExternalRefRule("consolidation target needs a value"))));
    }
}
