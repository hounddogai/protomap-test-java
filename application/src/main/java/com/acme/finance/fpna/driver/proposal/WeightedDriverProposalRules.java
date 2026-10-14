package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public final class WeightedDriverProposalRules {
    private WeightedDriverProposalRules() {}

    public static WeightedDriverProposalValidator defaultWeightedDriverProposalValidator() {
        return new WeightedDriverProposalValidator(
                new ArrayList<>(List.of(
                        new WeightedDriverProposalWeightRangeRule(5.9, 4441.4),
                        new WeightedDriverProposalStartsAtRangeRule(80, 255),
                        new WeightedDriverProposalCodePrefixRule("OPS"),
                        new WeightedDriverProposalFloorValueRangeRule(2.5, 1902.7),
                        new WeightedDriverProposalTitleLengthRule(16))));
    }
}
