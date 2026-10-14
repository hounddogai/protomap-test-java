package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationThresholdRules {
    private ConsolidationThresholdRules() {}

    public static ConsolidationThresholdValidator defaultConsolidationThresholdValidator() {
        return new ConsolidationThresholdValidator(
                new ArrayList<>(List.of(
                        new ConsolidationThresholdRequiredTitleRule("consolidation threshold needs an entry"),
                        new ConsolidationThresholdContactEmailLengthRule(64),
                        new ConsolidationThresholdRequiredInvoiceRefRule("consolidation threshold needs a value"))));
    }
}
