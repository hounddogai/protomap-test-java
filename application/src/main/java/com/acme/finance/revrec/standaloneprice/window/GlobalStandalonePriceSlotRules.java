package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public final class GlobalStandalonePriceSlotRules {
    private GlobalStandalonePriceSlotRules() {}

    public static GlobalStandalonePriceSlotValidator defaultGlobalStandalonePriceSlotValidator() {
        return new GlobalStandalonePriceSlotValidator(
                new ArrayList<>(List.of(
                        new GlobalStandalonePriceSlotRequiredNameRule("global standalone price slot needs a value"),
                        new GlobalStandalonePriceSlotPhoneLengthRule(16),
                        new GlobalStandalonePriceSlotCodeLengthRule(80))));
    }
}
