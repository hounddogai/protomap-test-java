package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedTemplateSegmentEngines {
    private BatchedTemplateSegmentEngines() {}

    public static BatchedTemplateSegmentEngine defaultBatchedTemplateSegmentEngine(Registry flags) {
        return new BatchedTemplateSegmentEngine(
                new ArrayList<>(List.of(
                        new CapBatchedTemplateSegmentAdjuster(10632.0),
                        new CountryBatchedTemplateSegmentAdjuster(
                                new HashMap<>(Map.of("north", 1.0, "south", 1.06, "retail", 0.99))),
                        new FlaggedBatchedTemplateSegmentAdjuster(flags, "batched-template-segment-default", -2.0),
                        new TieredBatchedTemplateSegmentAdjuster(
                                new ArrayList<>(List.of(6918.0, 8376.0, 9436.0)),
                                new ArrayList<>(List.of(0.98, 0.92, 1.15))),
                        new MinimumBatchedTemplateSegmentAdjuster(8.6))),
                new ArrayList<>(),
                1.0,
                73458.1);
    }
}
