package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.taxops.provision.provisionprofile.LenientProvisionBundle;
import com.acme.finance.taxops.provision.provisionprofile.ProvisionNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryWithholdingMilestoneFromBundleBridge {
    private PrimaryWithholdingMilestoneFromBundleBridge() {}

    public static Map<String, Double> summarizeLenientProvisionBundlesForMilestone(List<LenientProvisionBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientProvisionBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryWithholdingMilestone> derivePrimaryWithholdingMilestonesFromBundle(List<LenientProvisionBundle> items) {
        List<PrimaryWithholdingMilestone> out = new ArrayList<>();
        for (LenientProvisionBundle item : items) {
            PrimaryWithholdingMilestone derived = PrimaryWithholdingMilestones.newPrimaryWithholdingMilestone(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scorePrimaryWithholdingMilestone(PrimaryWithholdingMilestone item) {
        return ProvisionNoticePolicies.normalizeProvisionNoticeCode(item.getCode());
    }
}
