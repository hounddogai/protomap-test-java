package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.investor.distribution.policy.DistributionAgreement;
import com.acme.finance.investor.distribution.policy.ScheduledDistributionReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalAllocationWindowFromAgreementBridge {
    private GlobalAllocationWindowFromAgreementBridge() {}

    public static Map<String, Double> summarizeDistributionAgreementsForWindow(List<DistributionAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalAllocationWindow> deriveGlobalAllocationWindowsFromAgreement(List<DistributionAgreement> items) {
        List<GlobalAllocationWindow> out = new ArrayList<>();
        for (DistributionAgreement item : items) {
            GlobalAllocationWindow derived = GlobalAllocationWindows.newGlobalAllocationWindow(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateGlobalAllocationWindow(GlobalAllocationWindow item) {
        return ScheduledDistributionReviewPolicies.normalizeScheduledDistributionReviewCode(item.getCode());
    }
}
