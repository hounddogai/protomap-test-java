package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualSummaryEngines {
    private AccrualSummaryEngines() {}

    public static AccrualSummaryEngine defaultAccrualSummaryEngine(Registry flags) {
        return new AccrualSummaryEngine(
                new ArrayList<>(List.of(
                        new FlaggedAccrualSummaryAdjuster(flags, "accrual-summary-lenient", -8.0),
                        new CountryAccrualSummaryAdjuster(new HashMap<>(Map.of("central", 1.14))),
                        new MinimumAccrualSummaryAdjuster(13.5),
                        new PercentAccrualSummaryAdjuster(11.3))),
                new ArrayList<>(),
                2.1,
                47422.8);
    }
}
