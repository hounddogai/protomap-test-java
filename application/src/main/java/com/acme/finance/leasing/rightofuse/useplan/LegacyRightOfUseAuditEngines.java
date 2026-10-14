package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyRightOfUseAuditEngines {
    private LegacyRightOfUseAuditEngines() {}

    public static LegacyRightOfUseAuditEngine defaultLegacyRightOfUseAuditEngine() {
        return new LegacyRightOfUseAuditEngine(
                new ArrayList<>(List.of(
                        new MinimumLegacyRightOfUseAuditAdjuster(48.2),
                        new TieredLegacyRightOfUseAuditAdjuster(
                                new ArrayList<>(List.of(442.0, 7902.0, 9966.0)),
                                new ArrayList<>(List.of(1.06, 0.98, 1.1))),
                        new LocaleLegacyRightOfUseAuditAdjuster(new HashMap<>(Map.of("retail", 1.4, "south", 1.19))),
                        new LegacyRightOfUseAuditEndsAtOffsetAdjuster(1.62),
                        new RoundingLegacyRightOfUseAuditAdjuster(0.05),
                        new CapLegacyRightOfUseAuditAdjuster(3664.0))),
                new ArrayList<>(),
                3.1,
                20233.2);
    }
}
