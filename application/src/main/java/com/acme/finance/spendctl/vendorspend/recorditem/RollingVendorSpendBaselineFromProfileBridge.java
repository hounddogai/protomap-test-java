package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.spendctl.approvalchain.chainprofile.ApprovalChainAgreementPolicies;
import com.acme.finance.spendctl.approvalchain.chainprofile.GlobalApprovalChainProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingVendorSpendBaselineFromProfileBridge {
    private RollingVendorSpendBaselineFromProfileBridge() {}

    public static Map<String, Double> summarizeGlobalApprovalChainProfilesForBaseline(List<GlobalApprovalChainProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalApprovalChainProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RollingVendorSpendBaseline> deriveRollingVendorSpendBaselinesFromProfile(List<GlobalApprovalChainProfile> items) {
        List<RollingVendorSpendBaseline> out = new ArrayList<>();
        for (GlobalApprovalChainProfile item : items) {
            RollingVendorSpendBaseline derived = RollingVendorSpendBaselines.newRollingVendorSpendBaseline(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveRollingVendorSpendBaseline(RollingVendorSpendBaseline item) {
        return ApprovalChainAgreementPolicies.classifyApprovalChainAgreement(item.weightedLoad());
    }
}
