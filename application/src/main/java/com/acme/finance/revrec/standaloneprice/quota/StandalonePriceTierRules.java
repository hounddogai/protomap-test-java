package com.acme.finance.revrec.standaloneprice.quota;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceTierRules {
    private StandalonePriceTierRules() {}

    public static StandalonePriceTierValidator defaultStandalonePriceTierValidator() {
        return new StandalonePriceTierValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceTierRequiredNameRule("standalone price tier needs a value"),
                        new StandalonePriceTierRequiredNotesRule("standalone price tier needs a value"),
                        new StandalonePriceTierLimitRangeRule(120, 86400),
                        new StandalonePriceTierQuantityRangeRule(80, 120),
                        new StandalonePriceTierRequiredCodeRule("standalone price tier needs this field"),
                        new StandalonePriceTierNotesLengthRule(80))));
    }
}
