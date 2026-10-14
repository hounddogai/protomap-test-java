package com.acme.finance.revrec.billing.notice;

import com.acme.finance.revrec.billing.target.DefaultBillingSnapshot;
import com.acme.finance.revrec.billing.target.DefaultBillingSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalBillingNoticeFromSnapshotBridge {
    private RegionalBillingNoticeFromSnapshotBridge() {}

    public static Map<String, Double> summarizeDefaultBillingSnapshotsForNotice(List<DefaultBillingSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultBillingSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalBillingNotice> deriveRegionalBillingNoticesFromSnapshot(List<DefaultBillingSnapshot> items) {
        List<RegionalBillingNotice> out = new ArrayList<>();
        for (DefaultBillingSnapshot item : items) {
            RegionalBillingNotice derived = RegionalBillingNotices.newRegionalBillingNotice(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double summarizeRegionalBillingNotice(RegionalBillingNotice item) {
        return DefaultBillingSnapshotPolicies.defaultBillingSnapshotWeight(7, true);
    }
}
