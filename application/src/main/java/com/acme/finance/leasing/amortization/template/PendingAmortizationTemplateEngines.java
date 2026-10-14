package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingAmortizationTemplateEngines {
    private PendingAmortizationTemplateEngines() {}

    public static PendingAmortizationTemplateEngine defaultPendingAmortizationTemplateEngine(Registry flags) {
        return new PendingAmortizationTemplateEngine(
                new ArrayList<>(List.of(
                        new TieredPendingAmortizationTemplateAdjuster(
                                new ArrayList<>(List.of(1558.0, 4101.0, 6075.0, 9658.0)),
                                new ArrayList<>(List.of(0.85, 0.98, 0.96, 0.85))),
                        new CapPendingAmortizationTemplateAdjuster(23119.0),
                        new FlaggedPendingAmortizationTemplateAdjuster(flags, "pending-amortization-template-manual", -4.7),
                        new PercentPendingAmortizationTemplateAdjuster(14.1),
                        new RoundingPendingAmortizationTemplateAdjuster(5.0))),
                new ArrayList<>(),
                4.3,
                20063.1);
    }
}
