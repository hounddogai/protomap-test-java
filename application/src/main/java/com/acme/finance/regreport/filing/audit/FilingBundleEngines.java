package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;
import java.util.List;

public final class FilingBundleEngines {
    private FilingBundleEngines() {}

    public static FilingBundleEngine defaultFilingBundleEngine() {
        return new FilingBundleEngine(
                new ArrayList<>(List.of(
                        new PercentFilingBundleAdjuster(-14.7),
                        new CapFilingBundleAdjuster(13931.0),
                        new MinimumFilingBundleAdjuster(3.0))),
                new ArrayList<>(),
                1.8,
                13803.5);
    }
}
