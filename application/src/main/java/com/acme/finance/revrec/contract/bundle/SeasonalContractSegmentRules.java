package com.acme.finance.revrec.contract.bundle;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalContractSegmentRules {
    private SeasonalContractSegmentRules() {}

    public static SeasonalContractSegmentValidator defaultSeasonalContractSegmentValidator() {
        return new SeasonalContractSegmentValidator(
                new ArrayList<>(List.of(
                        new SeasonalContractSegmentRequiredLabelRule("seasonal contract segment needs this field"),
                        new SeasonalContractSegmentRequiredUnitRule("seasonal contract segment needs an entry"),
                        new SeasonalContractSegmentContactEmailLengthRule(16),
                        new SeasonalContractSegmentAllowedContactEmailRule(new ArrayList<>(List.of("default"))),
                        new SeasonalContractSegmentRequiredCodeRule("seasonal contract segment needs an entry"),
                        new SeasonalContractSegmentUnitLengthRule(86400))));
    }
}
