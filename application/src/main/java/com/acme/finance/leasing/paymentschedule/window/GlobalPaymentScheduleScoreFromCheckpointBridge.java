package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.leasing.rightofuse.checkpoint.RightOfUseCheckpoint;
import com.acme.finance.leasing.rightofuse.checkpoint.RightOfUseCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalPaymentScheduleScoreFromCheckpointBridge {
    private GlobalPaymentScheduleScoreFromCheckpointBridge() {}

    public static Map<String, Double> summarizeRightOfUseCheckpointsForScore(List<RightOfUseCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalPaymentScheduleScore> deriveGlobalPaymentScheduleScoresFromCheckpoint(List<RightOfUseCheckpoint> items) {
        List<GlobalPaymentScheduleScore> out = new ArrayList<>();
        for (RightOfUseCheckpoint item : items) {
            GlobalPaymentScheduleScore derived = GlobalPaymentScheduleScores.newGlobalPaymentScheduleScore(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double matchGlobalPaymentScheduleScore(GlobalPaymentScheduleScore item) {
        return RightOfUseCheckpointPolicies.rightOfUseCheckpointWeight(7, true);
    }
}
