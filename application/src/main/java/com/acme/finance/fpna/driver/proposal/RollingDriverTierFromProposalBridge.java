package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.fpna.scenario.proposal.RegionalScenarioProposal;
import com.acme.finance.fpna.scenario.proposal.ScenarioAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingDriverTierFromProposalBridge {
    private RollingDriverTierFromProposalBridge() {}

    public static Map<String, Double> summarizeRegionalScenarioProposalsForTier(List<RegionalScenarioProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalScenarioProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RollingDriverTier> deriveRollingDriverTiersFromProposal(List<RegionalScenarioProposal> items) {
        List<RollingDriverTier> out = new ArrayList<>();
        for (RegionalScenarioProposal item : items) {
            RollingDriverTier derived = RollingDriverTiers.newRollingDriverTier(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double applyRollingDriverTier(RollingDriverTier item) {
        return ScenarioAgreementPolicies.scenarioAgreementWeight(5, true);
    }
}
