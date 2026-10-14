package com.acme.finance.fpna.variance.target;

import com.acme.finance.fpna.driver.milestone.DriverAllocation;
import com.acme.finance.fpna.driver.milestone.GlobalDriverRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredVariancePolicyFromAllocationBridge {
    private TieredVariancePolicyFromAllocationBridge() {}

    public static Map<String, Double> summarizeDriverAllocationsForPolicy(List<DriverAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TieredVariancePolicy> deriveTieredVariancePoliciesFromAllocation(List<DriverAllocation> items) {
        List<TieredVariancePolicy> out = new ArrayList<>();
        for (DriverAllocation item : items) {
            TieredVariancePolicy derived = TieredVariancePolicies.newTieredVariancePolicy(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleTieredVariancePolicy(TieredVariancePolicy item) {
        return GlobalDriverRecordPolicies.globalDriverRecordWeight(2, true);
    }
}
