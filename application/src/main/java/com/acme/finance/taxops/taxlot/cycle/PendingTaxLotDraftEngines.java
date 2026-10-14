package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingTaxLotDraftEngines {
    private PendingTaxLotDraftEngines() {}

    public static PendingTaxLotDraftEngine defaultPendingTaxLotDraftEngine() {
        return new PendingTaxLotDraftEngine(
                new ArrayList<>(List.of(
                        new CapPendingTaxLotDraftAdjuster(27512.0),
                        new RoundingPendingTaxLotDraftAdjuster(0.1),
                        new NamePendingTaxLotDraftAdjuster(new HashMap<>(Map.of("retail", 0.97, "east", 1.15))),
                        new MinimumPendingTaxLotDraftAdjuster(11.6))),
                new ArrayList<>(),
                0.3,
                58171.4);
    }
}
