package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.regreport.submission.reservation.SubmissionGroup;
import com.acme.finance.regreport.submission.reservation.SubmissionSchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionMilestoneFromGroupBridge {
    private SubmissionMilestoneFromGroupBridge() {}

    public static Map<String, Double> summarizeSubmissionGroupsForMilestone(List<SubmissionGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionMilestone> deriveSubmissionMilestonesFromGroup(List<SubmissionGroup> items) {
        List<SubmissionMilestone> out = new ArrayList<>();
        for (SubmissionGroup item : items) {
            SubmissionMilestone derived = SubmissionMilestones.newSubmissionMilestone(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String estimateSubmissionMilestone(SubmissionMilestone item) {
        return SubmissionSchedulePolicies.normalizeSubmissionScheduleCode(item.getCode());
    }
}
