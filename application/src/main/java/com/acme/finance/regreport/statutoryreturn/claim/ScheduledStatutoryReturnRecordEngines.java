package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledStatutoryReturnRecordEngines {
    private ScheduledStatutoryReturnRecordEngines() {}

    public static ScheduledStatutoryReturnRecordEngine defaultScheduledStatutoryReturnRecordEngine() {
        return new ScheduledStatutoryReturnRecordEngine(
                new ArrayList<>(List.of(
                        new PercentScheduledStatutoryReturnRecordAdjuster(13.7),
                        new CapScheduledStatutoryReturnRecordAdjuster(48583.0),
                        new TitleScheduledStatutoryReturnRecordAdjuster(new HashMap<>(Map.of("retail", 0.84))))),
                new ArrayList<>(),
                3.7,
                4601.0);
    }
}
