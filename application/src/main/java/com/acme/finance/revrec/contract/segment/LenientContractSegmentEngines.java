package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientContractSegmentEngines {
    private LenientContractSegmentEngines() {}

    public static LenientContractSegmentEngine defaultLenientContractSegmentEngine(Registry flags) {
        return new LenientContractSegmentEngine(
                new ArrayList<>(List.of(
                        new PercentLenientContractSegmentAdjuster(-11.3),
                        new RoundingLenientContractSegmentAdjuster(1.0),
                        new TitleLenientContractSegmentAdjuster(new HashMap<>(Map.of("north", 0.82, "east", 1.1))),
                        new FlaggedLenientContractSegmentAdjuster(flags, "lenient-contract-segment-lenient", 4.9),
                        new TieredLenientContractSegmentAdjuster(
                                new ArrayList<>(List.of(6607.0, 9091.0, 9505.0)),
                                new ArrayList<>(List.of(1.01, 0.95, 0.97))),
                        new CapLenientContractSegmentAdjuster(43463.0))),
                new ArrayList<>(),
                1.9,
                5645.3);
    }
}
