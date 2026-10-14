package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VarianceTemplateEngines {
    private VarianceTemplateEngines() {}

    public static VarianceTemplateEngine defaultVarianceTemplateEngine(Registry flags) {
        return new VarianceTemplateEngine(
                new ArrayList<>(List.of(
                        new TieredVarianceTemplateAdjuster(
                                new ArrayList<>(List.of(7351.0, 9198.0, 9751.0)),
                                new ArrayList<>(List.of(0.94, 1.12, 0.9))),
                        new PercentVarianceTemplateAdjuster(5.8),
                        new FlaggedVarianceTemplateAdjuster(flags, "variance-template-default", 2.2))),
                new ArrayList<>(),
                2.0,
                77149.7);
    }
}
