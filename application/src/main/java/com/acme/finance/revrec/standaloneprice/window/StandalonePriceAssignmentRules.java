package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceAssignmentRules {
    private StandalonePriceAssignmentRules() {}

    public static StandalonePriceAssignmentValidator defaultStandalonePriceAssignmentValidator() {
        return new StandalonePriceAssignmentValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceAssignmentAllowedSegmentRule(new ArrayList<>(List.of("batched"))),
                        new StandalonePriceAssignmentFiscalPeriodLengthRule(80),
                        new StandalonePriceAssignmentQuantityRangeRule(3600, 86400))));
    }
}
