package com.acme.finance.regreport.statutoryreturn.notice;

import com.acme.finance.regreport.template.manifest.FallbackTemplateManifest;
import com.acme.finance.regreport.template.manifest.RegionalTemplateTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StatutoryReturnEntryFromManifestBridge {
    private StatutoryReturnEntryFromManifestBridge() {}

    public static Map<String, Double> summarizeFallbackTemplateManifestsForEntry(List<FallbackTemplateManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackTemplateManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<StatutoryReturnEntry> deriveStatutoryReturnEntriesFromManifest(List<FallbackTemplateManifest> items) {
        List<StatutoryReturnEntry> out = new ArrayList<>();
        for (FallbackTemplateManifest item : items) {
            StatutoryReturnEntry derived = StatutoryReturnEntries.newStatutoryReturnEntry(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double deriveStatutoryReturnEntry(StatutoryReturnEntry item) {
        return RegionalTemplateTierPolicies.regionalTemplateTierWeight(2, true);
    }
}
