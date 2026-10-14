package com.acme.finance.closeops.consolidation.profile;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationProfileRules {
    private ConsolidationProfileRules() {}

    public static ConsolidationProfileValidator defaultConsolidationProfileValidator() {
        return new ConsolidationProfileValidator(
                new ArrayList<>(List.of(
                        new ConsolidationProfileCodePrefixRule("REF"),
                        new ConsolidationProfileRequiredCodeRule("consolidation profile needs an entry"),
                        new ConsolidationProfileRequiredGlAccountRule("consolidation profile needs this field"),
                        new ConsolidationProfileCodeLengthRule(16),
                        new ConsolidationProfileCountryLengthRule(16),
                        new ConsolidationProfileMaximumRangeRule(6.6, 418.4))));
    }
}
