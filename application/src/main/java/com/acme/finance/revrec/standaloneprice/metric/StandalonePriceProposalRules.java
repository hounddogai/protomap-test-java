package com.acme.finance.revrec.standaloneprice.metric;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceProposalRules {
    private StandalonePriceProposalRules() {}

    public static StandalonePriceProposalValidator defaultStandalonePriceProposalValidator() {
        return new StandalonePriceProposalValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceProposalApprovalLimitRangeRule(7.9, 3787.7),
                        new StandalonePriceProposalQuantityRangeRule(80, 1000),
                        new StandalonePriceProposalVersionRangeRule(32, 120))));
    }
}
