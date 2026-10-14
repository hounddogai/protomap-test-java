package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementManifestReports {
    private BankStatementManifestReports() {}

    public static BankStatementManifestReport buildBankStatementManifestReport(String title, List<BankStatementManifest> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BankStatementManifest item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BankStatementManifestReport(title, totals, counts, clock.now());
    }
}
