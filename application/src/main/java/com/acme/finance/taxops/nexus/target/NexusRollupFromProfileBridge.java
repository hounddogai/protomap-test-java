package com.acme.finance.taxops.nexus.target;

import com.acme.finance.taxops.provision.profile.ProvisionProfile;
import com.acme.finance.taxops.provision.profile.ProvisionProfilePolicies;
import com.acme.finance.taxops.withholding.profile.StrictWithholdingProfile;
import com.acme.finance.taxops.withholding.profile.StrictWithholdingProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusRollupFromProfileBridge {
    private NexusRollupFromProfileBridge() {}

    public static Map<String, Double> summarizeProvisionProfilesForRollup(List<ProvisionProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<NexusRollup> deriveNexusRollupsFromProfile(List<ProvisionProfile> items) {
        List<NexusRollup> out = new ArrayList<>();
        for (ProvisionProfile item : items) {
            NexusRollup derived = NexusRollups.newNexusRollup(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateNexusRollup(NexusRollup item) {
        return ProvisionProfilePolicies.provisionProfileBucket(item.projectedTotal());
    }

    public static Map<String, Double> summarizeStrictWithholdingProfilesForRollup(List<StrictWithholdingProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictWithholdingProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<NexusRollup> deriveNexusRollupsFromProfileExtra(List<StrictWithholdingProfile> items) {
        List<NexusRollup> out = new ArrayList<>();
        for (StrictWithholdingProfile item : items) {
            NexusRollup derived = NexusRollups.newNexusRollup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateNexusRollupExtra(NexusRollup item) {
        return StrictWithholdingProfilePolicies.strictWithholdingProfileBucket(item.projectedTotal());
    }
}
