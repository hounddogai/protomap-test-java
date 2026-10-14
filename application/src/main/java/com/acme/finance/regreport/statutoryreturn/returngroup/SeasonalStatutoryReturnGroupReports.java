package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SeasonalStatutoryReturnGroupReports {
    private SeasonalStatutoryReturnGroupReports() {}

    public static SeasonalStatutoryReturnGroupReport buildSeasonalStatutoryReturnGroupReport(String title, List<SeasonalStatutoryReturnGroup> items, Clock clock) {
        Map<String, List<SeasonalStatutoryReturnGroup>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SeasonalStatutoryReturnGroup>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SeasonalStatutoryReturnGroup> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SeasonalStatutoryReturnGroupReport(title, totals, counts, clock.now());
    }
}
