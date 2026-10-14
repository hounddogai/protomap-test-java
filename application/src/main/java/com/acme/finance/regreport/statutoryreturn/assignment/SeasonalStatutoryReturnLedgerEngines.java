package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalStatutoryReturnLedgerEngines {
    private SeasonalStatutoryReturnLedgerEngines() {}

    public static SeasonalStatutoryReturnLedgerEngine defaultSeasonalStatutoryReturnLedgerEngine() {
        return new SeasonalStatutoryReturnLedgerEngine(
                new ArrayList<>(List.of(
                        new RoundingSeasonalStatutoryReturnLedgerAdjuster(0.5),
                        new LabelSeasonalStatutoryReturnLedgerAdjuster(new HashMap<>(Map.of("north", 0.79))),
                        new SeasonalStatutoryReturnLedgerDurationMinutesOffsetAdjuster(1.56))),
                new ArrayList<>(),
                4.8,
                65744.7);
    }
}
