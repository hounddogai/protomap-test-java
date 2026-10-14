package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.spendctl.approvalchain.request.ApprovalChainSchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalApprovalChainProfileFromScheduleBridge {
    private GlobalApprovalChainProfileFromScheduleBridge() {}

    public static Map<String, Double> summarizeApprovalChainSchedulesForProfile(List<ApprovalChainSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalApprovalChainProfile> deriveGlobalApprovalChainProfilesFromSchedule(List<ApprovalChainSchedule> items) {
        List<GlobalApprovalChainProfile> out = new ArrayList<>();
        for (ApprovalChainSchedule item : items) {
            GlobalApprovalChainProfile derived = GlobalApprovalChainProfiles.newGlobalApprovalChainProfile(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }
}
