package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.credit.exposure.proposal.ScheduledExposureProposal;
import com.acme.finance.credit.exposure.proposal.ScheduledExposureProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ExposurePlanFromProposalBridge {
    private ExposurePlanFromProposalBridge() {}

    public static Map<String, Double> summarizeScheduledExposureProposalsForPlan(List<ScheduledExposureProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledExposureProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ExposurePlan> deriveExposurePlansFromProposal(List<ScheduledExposureProposal> items) {
        List<ExposurePlan> out = new ArrayList<>();
        for (ScheduledExposureProposal item : items) {
            ExposurePlan derived = ExposurePlans.newExposurePlan(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planExposurePlan(ExposurePlan item) {
        return ScheduledExposureProposalPolicies.scheduledExposureProposalBucket(item.netLoad());
    }
}
