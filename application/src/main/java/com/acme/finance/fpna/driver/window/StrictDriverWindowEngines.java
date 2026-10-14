package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictDriverWindowEngines {
    private StrictDriverWindowEngines() {}

    public static StrictDriverWindowEngine defaultStrictDriverWindowEngine(Registry flags) {
        return new StrictDriverWindowEngine(
                new ArrayList<>(List.of(
                        new TitleStrictDriverWindowAdjuster(new HashMap<>(Map.of("online", 0.75, "west", 0.75))),
                        new TieredStrictDriverWindowAdjuster(
                                new ArrayList<>(List.of(4129.0, 6101.0, 8422.0)),
                                new ArrayList<>(List.of(0.9, 1.08, 1.18))),
                        new RoundingStrictDriverWindowAdjuster(0.1),
                        new FlaggedStrictDriverWindowAdjuster(flags, "strict-driver-window-regional", -6.4),
                        new StrictDriverWindowBookingDateOffsetAdjuster(1.66))),
                new ArrayList<>(),
                4.5,
                8916.4);
    }
}
