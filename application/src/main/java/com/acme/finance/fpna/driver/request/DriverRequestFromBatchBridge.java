package com.acme.finance.fpna.driver.request;

import com.acme.finance.fpna.headcountplan.preference.HeadcountPlanBatch;
import com.acme.finance.fpna.headcountplan.preference.ScheduledHeadcountPlanManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverRequestFromBatchBridge {
    private DriverRequestFromBatchBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanBatchesForRequest(List<HeadcountPlanBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DriverRequest> deriveDriverRequestsFromBatch(List<HeadcountPlanBatch> items) {
        List<DriverRequest> out = new ArrayList<>();
        for (HeadcountPlanBatch item : items) {
            DriverRequest derived = DriverRequests.newDriverRequest(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleDriverRequest(DriverRequest item) {
        return ScheduledHeadcountPlanManifestPolicies.scheduledHeadcountPlanManifestBucket(item.netValue());
    }
}
