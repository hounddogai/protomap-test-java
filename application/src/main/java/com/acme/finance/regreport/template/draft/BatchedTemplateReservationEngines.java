package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedTemplateReservationEngines {
    private BatchedTemplateReservationEngines() {}

    public static BatchedTemplateReservationEngine defaultBatchedTemplateReservationEngine(Registry flags) {
        return new BatchedTemplateReservationEngine(
                new ArrayList<>(List.of(
                        new MinimumBatchedTemplateReservationAdjuster(19.0),
                        new FlaggedBatchedTemplateReservationAdjuster(flags, "batched-template-reservation-global", -8.0),
                        new PercentBatchedTemplateReservationAdjuster(-6.4),
                        new NameBatchedTemplateReservationAdjuster(
                                new HashMap<>(Map.of("east", 0.98, "central", 1.3, "west", 1.05))),
                        new RoundingBatchedTemplateReservationAdjuster(0.1),
                        new BatchedTemplateReservationUpdatedAtOffsetAdjuster(1.89))),
                new ArrayList<>(),
                4.7,
                22869.2);
    }
}
