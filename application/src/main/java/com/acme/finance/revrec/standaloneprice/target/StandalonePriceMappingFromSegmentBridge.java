package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.revrec.contract.bundle.ContractAdjustmentPolicies;
import com.acme.finance.revrec.contract.bundle.SeasonalContractSegment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceMappingFromSegmentBridge {
    private StandalonePriceMappingFromSegmentBridge() {}

    public static Map<String, Double> summarizeSeasonalContractSegmentsForMapping(List<SeasonalContractSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalContractSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceMapping> deriveStandalonePriceMappingsFromSegment(List<SeasonalContractSegment> items) {
        List<StandalonePriceMapping> out = new ArrayList<>();
        for (SeasonalContractSegment item : items) {
            StandalonePriceMapping derived = StandalonePriceMappings.newStandalonePriceMapping(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyStandalonePriceMapping(StandalonePriceMapping item) {
        return ContractAdjustmentPolicies.normalizeContractAdjustmentCode(item.getCode());
    }
}
