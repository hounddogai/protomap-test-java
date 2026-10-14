package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public final class LegacyNavProposalRules {
    private LegacyNavProposalRules() {}

    public static LegacyNavProposalValidator defaultLegacyNavProposalValidator() {
        return new LegacyNavProposalValidator(
                new ArrayList<>(List.of(
                        new LegacyNavProposalQuantityRangeRule(32, 3600),
                        new LegacyNavProposalRequiredLabelRule("legacy nav proposal needs an entry"),
                        new LegacyNavProposalRevisionRangeRule(32, 80),
                        new LegacyNavProposalChannelLengthRule(255),
                        new LegacyNavProposalCodeLengthRule(86400),
                        new LegacyNavProposalRateRangeRule(1.6, 4137.4))));
    }
}
