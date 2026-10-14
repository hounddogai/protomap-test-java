package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingRecordEngines {
    private FilingRecordEngines() {}

    public static FilingRecordEngine defaultFilingRecordEngine(Registry flags) {
        return new FilingRecordEngine(
                new ArrayList<>(List.of(
                        new FilingRecordRateOffsetAdjuster(1.72),
                        new FlaggedFilingRecordAdjuster(flags, "filing-record-global", -5.9),
                        new CapFilingRecordAdjuster(13030.0),
                        new TitleFilingRecordAdjuster(new HashMap<>(Map.of("retail", 0.97, "online", 1.06))))),
                new ArrayList<>(),
                5.0,
                17275.2);
    }
}
