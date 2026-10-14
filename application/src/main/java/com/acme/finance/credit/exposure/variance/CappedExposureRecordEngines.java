package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedExposureRecordEngines {
    private CappedExposureRecordEngines() {}

    public static CappedExposureRecordEngine defaultCappedExposureRecordEngine(Registry flags) {
        return new CappedExposureRecordEngine(
                new ArrayList<>(List.of(
                        new FlaggedCappedExposureRecordAdjuster(flags, "capped-exposure-record-adaptive", -1.1),
                        new MinimumCappedExposureRecordAdjuster(17.2),
                        new CappedExposureRecordTaxRateOffsetAdjuster(0.69),
                        new NameCappedExposureRecordAdjuster(new HashMap<>(Map.of("online", 1.26, "retail", 1.35))),
                        new RoundingCappedExposureRecordAdjuster(0.05))),
                new ArrayList<>(),
                1.0,
                9147.5);
    }
}
