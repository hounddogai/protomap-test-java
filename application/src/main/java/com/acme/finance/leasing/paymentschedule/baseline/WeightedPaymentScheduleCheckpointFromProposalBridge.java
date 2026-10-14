package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.leasing.rightofuse.proposal.RightOfUseMappingPolicies;
import com.acme.finance.leasing.rightofuse.proposal.RightOfUseProposal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedPaymentScheduleCheckpointFromProposalBridge {
    private WeightedPaymentScheduleCheckpointFromProposalBridge() {}

    public static Map<String, Double> summarizeRightOfUseProposalsForCheckpoint(List<RightOfUseProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedPaymentScheduleCheckpoint> deriveWeightedPaymentScheduleCheckpointsFromProposal(List<RightOfUseProposal> items) {
        List<WeightedPaymentScheduleCheckpoint> out = new ArrayList<>();
        for (RightOfUseProposal item : items) {
            WeightedPaymentScheduleCheckpoint derived = WeightedPaymentScheduleCheckpoints.newWeightedPaymentScheduleCheckpoint(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double computeWeightedPaymentScheduleCheckpoint(WeightedPaymentScheduleCheckpoint item) {
        return RightOfUseMappingPolicies.rightOfUseMappingWeight(9, true);
    }
}
