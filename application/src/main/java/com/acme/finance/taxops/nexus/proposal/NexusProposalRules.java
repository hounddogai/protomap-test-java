package com.acme.finance.taxops.nexus.proposal;

import java.util.ArrayList;
import java.util.List;

public final class NexusProposalRules {
    private NexusProposalRules() {}

    public static NexusProposalValidator defaultNexusProposalValidator() {
        return new NexusProposalValidator(
                new ArrayList<>(List.of(
                        new NexusProposalRequiredFiscalPeriodRule("nexus proposal needs an entry"),
                        new NexusProposalRegionLengthRule(86400),
                        new NexusProposalFiscalPeriodLengthRule(255),
                        new NexusProposalBatchSizeRangeRule(32, 3600))));
    }
}
