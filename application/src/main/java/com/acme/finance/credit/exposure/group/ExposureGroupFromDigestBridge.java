package com.acme.finance.credit.exposure.group;

import com.acme.finance.credit.collateral.digest.CollateralDigest;
import com.acme.finance.credit.collateral.digest.CollateralSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposureGroupFromDigestBridge {
    private ExposureGroupFromDigestBridge() {}

    public static Map<String, Double> summarizeCollateralDigestsForGroup(List<CollateralDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ExposureGroup> deriveExposureGroupsFromDigest(List<CollateralDigest> items) {
        List<ExposureGroup> out = new ArrayList<>();
        for (CollateralDigest item : items) {
            ExposureGroup derived = ExposureGroups.newExposureGroup(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeExposureGroup(ExposureGroup item) {
        return CollateralSegmentPolicies.collateralSegmentBucket(item.netLoad());
    }
}
