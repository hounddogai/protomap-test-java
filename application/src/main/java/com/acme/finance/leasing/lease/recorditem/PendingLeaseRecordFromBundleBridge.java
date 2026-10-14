package com.acme.finance.leasing.lease.recorditem;

import com.acme.finance.leasing.lease.bundle.LeaseBundle;
import com.acme.finance.leasing.lease.bundle.PendingLeaseOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingLeaseRecordFromBundleBridge {
    private PendingLeaseRecordFromBundleBridge() {}

    public static Map<String, Double> summarizeLeaseBundlesForRecord(List<LeaseBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PendingLeaseRecord> derivePendingLeaseRecordsFromBundle(List<LeaseBundle> items) {
        List<PendingLeaseRecord> out = new ArrayList<>();
        for (LeaseBundle item : items) {
            PendingLeaseRecord derived = PendingLeaseRecords.newPendingLeaseRecord(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizePendingLeaseRecord(PendingLeaseRecord item) {
        return PendingLeaseOverridePolicies.pendingLeaseOverrideBucket(item.projectedVolume());
    }
}
