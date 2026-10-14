package com.acme.finance.spendctl.vendorspend.audit;

import com.acme.finance.spendctl.policybreach.plan.PolicyBreachPlanPolicies;
import com.acme.finance.spendctl.policybreach.plan.RollingPolicyBreachSegment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendAuditFromSegmentBridge {
    private VendorSpendAuditFromSegmentBridge() {}

    public static Map<String, Double> summarizeRollingPolicyBreachSegmentsForAudit(List<RollingPolicyBreachSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingPolicyBreachSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendAudit> deriveVendorSpendAuditsFromSegment(List<RollingPolicyBreachSegment> items) {
        List<VendorSpendAudit> out = new ArrayList<>();
        for (RollingPolicyBreachSegment item : items) {
            VendorSpendAudit derived = VendorSpendAudits.newVendorSpendAudit(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitVendorSpendAudit(VendorSpendAudit item) {
        return PolicyBreachPlanPolicies.policyBreachPlanBucket(item.projectedVolume());
    }
}
