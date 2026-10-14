package com.acme.finance.revrec.standaloneprice.digest;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceDigestRules {
    private StandalonePriceDigestRules() {}

    public static StandalonePriceDigestValidator defaultStandalonePriceDigestValidator() {
        return new StandalonePriceDigestValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceDigestBookingDateRangeRule(32, 255),
                        new StandalonePriceDigestCodeLengthRule(120),
                        new StandalonePriceDigestVersionRangeRule(32, 1000))));
    }
}
