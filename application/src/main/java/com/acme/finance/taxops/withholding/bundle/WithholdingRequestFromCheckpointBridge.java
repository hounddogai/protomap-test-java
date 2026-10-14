package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.taxops.withholding.checkpoint.WithholdingCheckpoint;
import com.acme.finance.taxops.withholding.checkpoint.WithholdingSchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingRequestFromCheckpointBridge {
    private WithholdingRequestFromCheckpointBridge() {}

    public static Map<String, Double> summarizeWithholdingCheckpointsForRequest(List<WithholdingCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingRequest> deriveWithholdingRequestsFromCheckpoint(List<WithholdingCheckpoint> items) {
        List<WithholdingRequest> out = new ArrayList<>();
        for (WithholdingCheckpoint item : items) {
            WithholdingRequest derived = WithholdingRequests.newWithholdingRequest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planWithholdingRequest(WithholdingRequest item) {
        return WithholdingSchedulePolicies.normalizeWithholdingScheduleCode(item.getCode());
    }
}
