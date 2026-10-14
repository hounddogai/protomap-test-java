package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAllocationBaselineRules {
    private LegacyAllocationBaselineRules() {}

    public static LegacyAllocationBaselineValidator defaultLegacyAllocationBaselineValidator() {
        return new LegacyAllocationBaselineValidator(
                new ArrayList<>(List.of(
                        new LegacyAllocationBaselineApprovalLimitRangeRule(1.3, 3046.6),
                        new LegacyAllocationBaselineRequiredInvoiceRefRule("legacy allocation baseline needs an entry"),
                        new LegacyAllocationBaselineRequiredCodeRule("legacy allocation baseline needs this field"),
                        new LegacyAllocationBaselineRequiredNameRule("legacy allocation baseline needs an entry"),
                        new LegacyAllocationBaselineCodeLengthRule(64),
                        new LegacyAllocationBaselineInvoiceRefLengthRule(32))));
    }
}
