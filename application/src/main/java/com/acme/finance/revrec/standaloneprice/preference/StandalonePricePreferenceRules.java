package com.acme.finance.revrec.standaloneprice.preference;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePricePreferenceRules {
    private StandalonePricePreferenceRules() {}

    public static StandalonePricePreferenceValidator defaultStandalonePricePreferenceValidator() {
        return new StandalonePricePreferenceValidator(
                new ArrayList<>(List.of(
                        new StandalonePricePreferenceRequiredCodeRule("standalone price preference needs an entry"),
                        new StandalonePricePreferenceRequiredCounterpartyRule("standalone price preference needs this field"),
                        new StandalonePricePreferenceSegmentLengthRule(86400),
                        new StandalonePricePreferenceNameLengthRule(86400))));
    }
}
