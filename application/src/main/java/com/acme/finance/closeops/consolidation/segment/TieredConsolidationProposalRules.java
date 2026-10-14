package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public final class TieredConsolidationProposalRules {
    private TieredConsolidationProposalRules() {}

    public static TieredConsolidationProposalValidator defaultTieredConsolidationProposalValidator() {
        return new TieredConsolidationProposalValidator(
                new ArrayList<>(List.of(
                        new TieredConsolidationProposalCodeLengthRule(86400),
                        new TieredConsolidationProposalRequiredNameRule("tiered consolidation proposal needs a value"),
                        new TieredConsolidationProposalRateRangeRule(9.9, 89.1))));
    }
}
