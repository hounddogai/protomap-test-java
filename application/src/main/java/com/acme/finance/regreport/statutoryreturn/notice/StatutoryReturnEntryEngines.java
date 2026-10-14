package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnEntryEngines {
    private StatutoryReturnEntryEngines() {}

    public static StatutoryReturnEntryEngine defaultStatutoryReturnEntryEngine(Registry flags) {
        return new StatutoryReturnEntryEngine(
                new ArrayList<>(List.of(
                        new StatutoryReturnEntryPriorityOffsetAdjuster(1.62),
                        new MinimumStatutoryReturnEntryAdjuster(31.9),
                        new RoundingStatutoryReturnEntryAdjuster(1.0),
                        new CapStatutoryReturnEntryAdjuster(11078.0),
                        new TieredStatutoryReturnEntryAdjuster(
                                new ArrayList<>(List.of(2255.0, 4297.0, 9313.0)),
                                new ArrayList<>(List.of(1.18, 1.07, 1.18))),
                        new FlaggedStatutoryReturnEntryAdjuster(flags, "statutory-return-entry-legacy", 3.1))),
                new ArrayList<>(),
                4.0,
                10312.0);
    }
}
