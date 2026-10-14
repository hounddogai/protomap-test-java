package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;
import java.util.List;

public final class FilingGroupEngines {
    private FilingGroupEngines() {}

    public static FilingGroupEngine defaultFilingGroupEngine() {
        return new FilingGroupEngine(
                new ArrayList<>(List.of(
                        new RoundingFilingGroupAdjuster(5.0),
                        new TieredFilingGroupAdjuster(
                                new ArrayList<>(List.of(1625.0, 2057.0, 7035.0, 7684.0)),
                                new ArrayList<>(List.of(1.15, 0.82, 1.19, 1.1))),
                        new FilingGroupMaximumOffsetAdjuster(1.76),
                        new MinimumFilingGroupAdjuster(24.4))),
                new ArrayList<>(),
                3.2,
                91024.3);
    }
}
