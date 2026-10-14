package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AmortizationProfileEngines {
    private AmortizationProfileEngines() {}

    public static AmortizationProfileEngine defaultAmortizationProfileEngine(Registry flags) {
        return new AmortizationProfileEngine(
                new ArrayList<>(List.of(
                        new PercentAmortizationProfileAdjuster(-6.3),
                        new TieredAmortizationProfileAdjuster(
                                new ArrayList<>(List.of(5776.0, 9024.0)),
                                new ArrayList<>(List.of(1.13, 1.01))),
                        new AmortizationProfileRetriesOffsetAdjuster(0.47),
                        new FlaggedAmortizationProfileAdjuster(flags, "amortization-profile-default", 6.5),
                        new CapAmortizationProfileAdjuster(34508.0),
                        new MinimumAmortizationProfileAdjuster(14.7))),
                new ArrayList<>(),
                0.2,
                91791.3);
    }
}
