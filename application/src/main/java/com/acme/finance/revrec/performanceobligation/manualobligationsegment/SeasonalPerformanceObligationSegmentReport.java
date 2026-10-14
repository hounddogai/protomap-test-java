package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.table.Table;
import com.acme.finance.kit.table.Tables;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/** Totals of seasonal performance obligation segments by region. */
public record SeasonalPerformanceObligationSegmentReport(
        String title,
        Map<String, Double> totals,
        Map<String, Integer> counts,
        int generatedAt) {
    public List<String> top(int count) {
        List<String> keys = new ArrayList<>(new TreeSet<>(totals.keySet()));
        List<String> ranked = Lists.sortedBy(keys, key -> totals.getOrDefault(key, 0.0));
        return Lists.take(ranked, count);
    }

    public String render() {
        Table table = Tables.newTable(title, new ArrayList<>(List.of("region", "count", "total", "share")));
        double grand = 0.0;
        for (Map.Entry<String, Double> entryValue : new TreeMap<>(totals).entrySet()) {
            String key = entryValue.getKey();
            double total = entryValue.getValue();
            grand += total;
        }
        for (Map.Entry<String, Double> entryValue : new TreeMap<>(totals).entrySet()) {
            String key = entryValue.getKey();
            double total = entryValue.getValue();
            try {
                table.addRow(
                    new ArrayList<>(List.of(
                            key,
                            Integer.toString(counts.getOrDefault(key, 0)),
                            String.format(Locale.ROOT, "%.2f", total),
                            String.format("%s%%", Numbers.percent(total, grand)))));
            } catch (RuntimeException failure) {
                continue;
            }
        }
        return table.render();
    }
}
