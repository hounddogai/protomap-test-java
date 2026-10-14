package com.acme.finance.closeops.consolidation.consolidationrule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationRecordEngines {
    private ConsolidationRecordEngines() {}

    public static ConsolidationRecordEngine defaultConsolidationRecordEngine(Registry flags) {
        return new ConsolidationRecordEngine(
                new ArrayList<>(List.of(
                        new TitleConsolidationRecordAdjuster(
                                new HashMap<>(Map.of("central", 1.23, "retail", 0.78, "east", 0.87))),
                        new TieredConsolidationRecordAdjuster(
                                new ArrayList<>(List.of(7032.0, 7773.0)),
                                new ArrayList<>(List.of(0.87, 0.86))),
                        new CapConsolidationRecordAdjuster(46946.0),
                        new FlaggedConsolidationRecordAdjuster(flags, "consolidation-record-lenient", -0.7),
                        new MinimumConsolidationRecordAdjuster(33.2),
                        new RoundingConsolidationRecordAdjuster(0.5))),
                new ArrayList<>(),
                0.8,
                31414.7);
    }
}
