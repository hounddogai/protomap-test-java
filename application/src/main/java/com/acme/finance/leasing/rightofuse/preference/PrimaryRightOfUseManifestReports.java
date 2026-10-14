package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryRightOfUseManifestReports {
    private PrimaryRightOfUseManifestReports() {}

    public static PrimaryRightOfUseManifestReport buildPrimaryRightOfUseManifestReport(String title, List<PrimaryRightOfUseManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PrimaryRightOfUseManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PrimaryRightOfUseManifestReport(title, totals, counts, clock.now());
    }
}
