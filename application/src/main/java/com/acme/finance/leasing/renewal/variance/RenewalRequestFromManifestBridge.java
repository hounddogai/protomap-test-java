package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.leasing.rightofuse.manifest.RightOfUseManifest;
import com.acme.finance.leasing.rightofuse.manifest.RightOfUseNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalRequestFromManifestBridge {
    private RenewalRequestFromManifestBridge() {}

    public static Map<String, Double> summarizeRightOfUseManifestsForRequest(List<RightOfUseManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalRequest> deriveRenewalRequestsFromManifest(List<RightOfUseManifest> items) {
        List<RenewalRequest> out = new ArrayList<>();
        for (RightOfUseManifest item : items) {
            RenewalRequest derived = RenewalRequests.newRenewalRequest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeRenewalRequest(RenewalRequest item) {
        return RightOfUseNoticePolicies.rightOfUseNoticeBucket(item.weightedVolume());
    }
}
