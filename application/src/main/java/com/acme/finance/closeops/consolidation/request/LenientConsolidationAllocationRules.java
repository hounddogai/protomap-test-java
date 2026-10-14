package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;

public final class LenientConsolidationAllocationRules {
    private LenientConsolidationAllocationRules() {}

    public static LenientConsolidationAllocationValidator defaultLenientConsolidationAllocationValidator() {
        return new LenientConsolidationAllocationValidator(
                new ArrayList<>(List.of(
                        new LenientConsolidationAllocationRequiredChecksumRule("lenient consolidation allocation needs a value"),
                        new LenientConsolidationAllocationNameLengthRule(3600),
                        new LenientConsolidationAllocationTaxRateRangeRule(3.4, 954.8),
                        new LenientConsolidationAllocationGlAccountLengthRule(86400),
                        new LenientConsolidationAllocationUpdatedAtRangeRule(80, 3600))));
    }
}
