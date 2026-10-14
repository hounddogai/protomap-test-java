package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultProvisionPreferenceReports {
    private DefaultProvisionPreferenceReports() {}

    public static DefaultProvisionPreferenceReport buildDefaultProvisionPreferenceReport(String title, List<DefaultProvisionPreference> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultProvisionPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultProvisionPreferenceReport(title, totals, counts, clock.now());
    }
}
