package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.closeops.consolidation.consolidationprofile.ConsolidationTier;
import com.acme.finance.closeops.consolidation.consolidationprofile.PrimaryConsolidationProfilePolicies;
import com.acme.finance.closeops.journal.tier.JournalTier;
import com.acme.finance.closeops.journal.tier.LenientJournalTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ConsolidationMappingFromTierBridge {
    private ConsolidationMappingFromTierBridge() {}

    public static Map<String, Double> summarizeJournalTiersForMapping(List<JournalTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ConsolidationMapping> deriveConsolidationMappingsFromTier(List<JournalTier> items) {
        List<ConsolidationMapping> out = new ArrayList<>();
        for (JournalTier item : items) {
            ConsolidationMapping derived = ConsolidationMappings.newConsolidationMapping(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeConsolidationMapping(ConsolidationMapping item) {
        return LenientJournalTierPolicies.lenientJournalTierBucket(item.projectedValue());
    }

    public static Map<String, Double> summarizeConsolidationTiersForMapping(List<ConsolidationTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ConsolidationMapping> deriveConsolidationMappingsFromTierExtra(List<ConsolidationTier> items) {
        List<ConsolidationMapping> out = new ArrayList<>();
        for (ConsolidationTier item : items) {
            ConsolidationMapping derived = ConsolidationMappings.newConsolidationMapping(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchConsolidationMapping(ConsolidationMapping item) {
        return PrimaryConsolidationProfilePolicies.normalizePrimaryConsolidationProfileCode(item.getCode());
    }
}
