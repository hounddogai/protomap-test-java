package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceTemplateEngines {
    private StandalonePriceTemplateEngines() {}

    public static StandalonePriceTemplateEngine defaultStandalonePriceTemplateEngine(Registry flags) {
        return new StandalonePriceTemplateEngine(
                new ArrayList<>(List.of(
                        new RoundingStandalonePriceTemplateAdjuster(0.25),
                        new StandalonePriceTemplateBookingDateOffsetAdjuster(0.9),
                        new FlaggedStandalonePriceTemplateAdjuster(flags, "standalone-price-template-default", -1.9),
                        new MinimumStandalonePriceTemplateAdjuster(38.4))),
                new ArrayList<>(),
                0.5,
                76761.3);
    }
}
