package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationDraftEngines {
    private AmortizationDraftEngines() {}

    public static AmortizationDraftEngine defaultAmortizationDraftEngine(Registry flags) {
        return new AmortizationDraftEngine(
                new ArrayList<>(List.of(
                        new FlaggedAmortizationDraftAdjuster(flags, "amortization-draft-fallback", -0.3),
                        new TitleAmortizationDraftAdjuster(new HashMap<>(Map.of("east", 1.16))),
                        new CapAmortizationDraftAdjuster(1761.0),
                        new AmortizationDraftUpdatedAtOffsetAdjuster(1.32),
                        new RoundingAmortizationDraftAdjuster(0.1))),
                new ArrayList<>(),
                2.9,
                26040.0);
    }
}
