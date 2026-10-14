package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationQuotaRules {
    private ConsolidationQuotaRules() {}

    public static ConsolidationQuotaValidator defaultConsolidationQuotaValidator() {
        return new ConsolidationQuotaValidator(
                new ArrayList<>(List.of(
                        new ConsolidationQuotaRequiredLabelRule("consolidation quota needs this field"),
                        new ConsolidationQuotaRequiredCodeRule("consolidation quota needs an entry"),
                        new ConsolidationQuotaQuantityRangeRule(255, 3600))));
    }
}
