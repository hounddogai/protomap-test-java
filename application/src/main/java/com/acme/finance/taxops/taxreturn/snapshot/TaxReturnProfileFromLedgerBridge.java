package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.taxops.nexus.estimate.NexusAdjustmentPolicies;
import com.acme.finance.taxops.nexus.estimate.NexusLedger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnProfileFromLedgerBridge {
    private TaxReturnProfileFromLedgerBridge() {}

    public static Map<String, Double> summarizeNexusLedgersForProfile(List<NexusLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnProfile> deriveTaxReturnProfilesFromLedger(List<NexusLedger> items) {
        List<TaxReturnProfile> out = new ArrayList<>();
        for (NexusLedger item : items) {
            TaxReturnProfile derived = TaxReturnProfiles.newTaxReturnProfile(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleTaxReturnProfile(TaxReturnProfile item) {
        return NexusAdjustmentPolicies.nexusAdjustmentWeight(1, true);
    }
}
