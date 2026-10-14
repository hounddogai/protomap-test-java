package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePricePolicyRules {
    private StandalonePricePolicyRules() {}

    public static StandalonePricePolicyValidator defaultStandalonePricePolicyValidator() {
        return new StandalonePricePolicyValidator(
                new ArrayList<>(List.of(
                        new StandalonePricePolicyBookingDateRangeRule(16, 86400),
                        new StandalonePricePolicyNotesLengthRule(86400),
                        new StandalonePricePolicyNameLengthRule(120),
                        new StandalonePricePolicyRequiredNameRule("standalone price policy needs this field"))));
    }
}
