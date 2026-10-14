package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledConsolidationQuotaRules {
    private ScheduledConsolidationQuotaRules() {}

    public static ScheduledConsolidationQuotaValidator defaultScheduledConsolidationQuotaValidator() {
        return new ScheduledConsolidationQuotaValidator(
                new ArrayList<>(List.of(
                        new ScheduledConsolidationQuotaAllowedLabelRule(
                                new ArrayList<>(List.of("lenient", "strict", "default"))),
                        new ScheduledConsolidationQuotaCodeLengthRule(32),
                        new ScheduledConsolidationQuotaRequiredCountryRule("scheduled consolidation quota needs an entry"),
                        new ScheduledConsolidationQuotaCodePrefixRule("ACM"),
                        new ScheduledConsolidationQuotaRequiredCodeRule("scheduled consolidation quota needs this field"))));
    }
}
