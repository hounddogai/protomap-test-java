package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseAuditEngines {
    private RightOfUseAuditEngines() {}

    public static RightOfUseAuditEngine defaultRightOfUseAuditEngine() {
        return new RightOfUseAuditEngine(
                new ArrayList<>(List.of(
                        new RightOfUseAuditRetriesOffsetAdjuster(0.09),
                        new ChannelRightOfUseAuditAdjuster(new HashMap<>(Map.of("east", 1.09, "retail", 1.26))),
                        new MinimumRightOfUseAuditAdjuster(42.5),
                        new RoundingRightOfUseAuditAdjuster(1.0))),
                new ArrayList<>(),
                3.7,
                17727.3);
    }
}
