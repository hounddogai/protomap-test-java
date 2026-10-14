package com.acme.finance.credit.collateral.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CappedCollateralManifestReports {
    private CappedCollateralManifestReports() {}

    public static CappedCollateralManifestReport buildCappedCollateralManifestReport(String title, List<CappedCollateralManifest> items, Clock clock) {
        Map<String, List<CappedCollateralManifest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CappedCollateralManifest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CappedCollateralManifest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CappedCollateralManifestReport(title, totals, counts, clock.now());
    }
}
