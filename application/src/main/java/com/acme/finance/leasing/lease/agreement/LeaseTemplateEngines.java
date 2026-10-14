package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseTemplateEngines {
    private LeaseTemplateEngines() {}

    public static LeaseTemplateEngine defaultLeaseTemplateEngine(Registry flags) {
        return new LeaseTemplateEngine(
                new ArrayList<>(List.of(
                        new FlaggedLeaseTemplateAdjuster(flags, "lease-template-global", 5.1),
                        new SourceLeaseTemplateAdjuster(new HashMap<>(Map.of("online", 0.84))),
                        new LeaseTemplateFxRateOffsetAdjuster(1.28),
                        new RoundingLeaseTemplateAdjuster(1.0))),
                new ArrayList<>(),
                1.0,
                50862.1);
    }
}
