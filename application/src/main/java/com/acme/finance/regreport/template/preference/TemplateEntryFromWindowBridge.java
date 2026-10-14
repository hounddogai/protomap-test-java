package com.acme.finance.regreport.template.preference;

import com.acme.finance.regreport.filing.checkpoint.FilingCheckpointPolicies;
import com.acme.finance.regreport.filing.checkpoint.FilingWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateEntryFromWindowBridge {
    private TemplateEntryFromWindowBridge() {}

    public static Map<String, Double> summarizeFilingWindowsForEntry(List<FilingWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateEntry> deriveTemplateEntriesFromWindow(List<FilingWindow> items) {
        List<TemplateEntry> out = new ArrayList<>();
        for (FilingWindow item : items) {
            TemplateEntry derived = TemplateEntries.newTemplateEntry(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleTemplateEntry(TemplateEntry item) {
        return FilingCheckpointPolicies.filingCheckpointBucket(item.weightedVolume());
    }
}
