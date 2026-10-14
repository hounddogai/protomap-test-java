package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnRecordEngines {
    private StatutoryReturnRecordEngines() {}

    public static StatutoryReturnRecordEngine defaultStatutoryReturnRecordEngine(Registry flags) {
        return new StatutoryReturnRecordEngine(
                new ArrayList<>(List.of(
                        new CapStatutoryReturnRecordAdjuster(21250.0),
                        new MinimumStatutoryReturnRecordAdjuster(45.3),
                        new SourceStatutoryReturnRecordAdjuster(new HashMap<>(Map.of("online", 1.07, "central", 1.37))),
                        new FlaggedStatutoryReturnRecordAdjuster(flags, "statutory-return-record-strict", 7.8))),
                new ArrayList<>(),
                4.5,
                54740.9);
    }
}
