package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.List;

public final class DefaultStandalonePriceProposalRules {
    private DefaultStandalonePriceProposalRules() {}

    public static DefaultStandalonePriceProposalValidator defaultDefaultStandalonePriceProposalValidator() {
        return new DefaultStandalonePriceProposalValidator(
                new ArrayList<>(List.of(
                        new DefaultStandalonePriceProposalWindowDaysRangeRule(32, 255),
                        new DefaultStandalonePriceProposalLabelLengthRule(32),
                        new DefaultStandalonePriceProposalRequiredRegionRule(
                                "default standalone price proposal needs this field"))));
    }
}
