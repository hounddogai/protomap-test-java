package com.acme.finance.leasing.amortization.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationAuditEngines {
    private AmortizationAuditEngines() {}

    public static AmortizationAuditEngine defaultAmortizationAuditEngine(Registry flags) {
        return new AmortizationAuditEngine(
                new ArrayList<>(List.of(
                        new MinimumAmortizationAuditAdjuster(25.9),
                        new FlaggedAmortizationAuditAdjuster(flags, "amortization-audit-batched", -1.7),
                        new AmortizationAuditAmountOffsetAdjuster(1.81),
                        new RoundingAmortizationAuditAdjuster(0.25),
                        new CountryAmortizationAuditAdjuster(
                                new HashMap<>(Map.of("online", 0.83, "north", 1.12, "central", 1.11))),
                        new PercentAmortizationAuditAdjuster(21.6))),
                new ArrayList<>(),
                5.0,
                93267.3);
    }
}
