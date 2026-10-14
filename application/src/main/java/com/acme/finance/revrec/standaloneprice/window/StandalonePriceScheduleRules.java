package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceScheduleRules {
    private StandalonePriceScheduleRules() {}

    public static StandalonePriceScheduleValidator defaultStandalonePriceScheduleValidator() {
        return new StandalonePriceScheduleValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceScheduleCodeLengthRule(1000),
                        new StandalonePriceScheduleTitleLengthRule(1000),
                        new StandalonePriceScheduleVisibleGuardRule(16),
                        new StandalonePriceScheduleRequiredInvoiceRefRule("standalone price schedule needs a value"),
                        new StandalonePriceScheduleMinimumRangeRule(2.9, 1656.3))));
    }
}
