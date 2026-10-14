package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.revrec.standaloneprice.ledger.StandalonePriceLedger;
import com.acme.finance.revrec.standaloneprice.ledger.StandalonePriceOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalContractSegmentFromLedgerBridge {
    private SeasonalContractSegmentFromLedgerBridge() {}

    public static Map<String, Double> summarizeStandalonePriceLedgersForSegment(List<StandalonePriceLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalContractSegment> deriveSeasonalContractSegmentsFromLedger(List<StandalonePriceLedger> items) {
        List<SeasonalContractSegment> out = new ArrayList<>();
        for (StandalonePriceLedger item : items) {
            SeasonalContractSegment derived = SeasonalContractSegments.newSeasonalContractSegment(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileSeasonalContractSegment(SeasonalContractSegment item) {
        return StandalonePriceOverridePolicies.standalonePriceOverrideWeight(8, true);
    }
}
