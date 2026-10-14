package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualRightOfUseAuditEngines {
    private ManualRightOfUseAuditEngines() {}

    public static ManualRightOfUseAuditEngine defaultManualRightOfUseAuditEngine(Registry flags) {
        return new ManualRightOfUseAuditEngine(
                new ArrayList<>(List.of(
                        new LabelManualRightOfUseAuditAdjuster(new HashMap<>(Map.of("retail", 1.09))),
                        new FlaggedManualRightOfUseAuditAdjuster(flags, "manual-right-of-use-audit-tiered", -2.7),
                        new ManualRightOfUseAuditQuantityOffsetAdjuster(1.48),
                        new MinimumManualRightOfUseAuditAdjuster(39.1))),
                new ArrayList<>(),
                0.9,
                83195.9);
    }
}
