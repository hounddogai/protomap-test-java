package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.revrec.contract.forecast.ContractForecastPolicies;
import com.acme.finance.revrec.contract.forecast.ContractMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceDigestFromMilestoneBridge {
    private StandalonePriceDigestFromMilestoneBridge() {}

    public static Map<String, Double> summarizeContractMilestonesForDigest(List<ContractMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceDigest> deriveStandalonePriceDigestsFromMilestone(List<ContractMilestone> items) {
        List<StandalonePriceDigest> out = new ArrayList<>();
        for (ContractMilestone item : items) {
            StandalonePriceDigest derived = StandalonePriceDigests.newStandalonePriceDigest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankStandalonePriceDigest(StandalonePriceDigest item) {
        return ContractForecastPolicies.classifyContractForecast(item.adjustedLoad());
    }
}
