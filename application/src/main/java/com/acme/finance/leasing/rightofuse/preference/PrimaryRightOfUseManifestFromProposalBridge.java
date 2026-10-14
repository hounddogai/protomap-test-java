package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.leasing.renewal.renewalproposal.GlobalRenewalProposal;
import com.acme.finance.leasing.renewal.renewalproposal.ScheduledRenewalRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryRightOfUseManifestFromProposalBridge {
    private PrimaryRightOfUseManifestFromProposalBridge() {}

    public static Map<String, Double> summarizeGlobalRenewalProposalsForManifest(List<GlobalRenewalProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalRenewalProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryRightOfUseManifest> derivePrimaryRightOfUseManifestsFromProposal(List<GlobalRenewalProposal> items) {
        List<PrimaryRightOfUseManifest> out = new ArrayList<>();
        for (GlobalRenewalProposal item : items) {
            PrimaryRightOfUseManifest derived = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planPrimaryRightOfUseManifest(PrimaryRightOfUseManifest item) {
        return ScheduledRenewalRollupPolicies.normalizeScheduledRenewalRollupCode(item.getCode());
    }
}
