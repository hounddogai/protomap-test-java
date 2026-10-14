package com.acme.finance.fpna.driver.ledger;

import com.acme.finance.fpna.driver.driveroverride.DriverProposal;
import com.acme.finance.fpna.driver.driveroverride.DriverVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultDriverTierFromProposalBridge {
    private DefaultDriverTierFromProposalBridge() {}

    public static Map<String, Double> summarizeDriverProposalsForTier(List<DriverProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultDriverTier> deriveDefaultDriverTiersFromProposal(List<DriverProposal> items) {
        List<DefaultDriverTier> out = new ArrayList<>();
        for (DriverProposal item : items) {
            DefaultDriverTier derived = DefaultDriverTiers.newDefaultDriverTier(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double mergeDefaultDriverTier(DefaultDriverTier item) {
        return DriverVariancePolicies.driverVarianceWeight(3, true);
    }
}
