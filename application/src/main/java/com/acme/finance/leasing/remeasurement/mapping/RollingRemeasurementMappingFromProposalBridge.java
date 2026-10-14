package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.leasing.paymentschedule.proposal.ScheduledPaymentScheduleProposal;
import com.acme.finance.leasing.paymentschedule.proposal.ScheduledPaymentScheduleProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingRemeasurementMappingFromProposalBridge {
    private RollingRemeasurementMappingFromProposalBridge() {}

    public static Map<String, Double> summarizeScheduledPaymentScheduleProposalsForMapping(List<ScheduledPaymentScheduleProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledPaymentScheduleProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RollingRemeasurementMapping> deriveRollingRemeasurementMappingsFromProposal(List<ScheduledPaymentScheduleProposal> items) {
        List<RollingRemeasurementMapping> out = new ArrayList<>();
        for (ScheduledPaymentScheduleProposal item : items) {
            RollingRemeasurementMapping derived = RollingRemeasurementMappings.newRollingRemeasurementMapping(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateRollingRemeasurementMapping(RollingRemeasurementMapping item) {
        return ScheduledPaymentScheduleProposalPolicies.normalizeScheduledPaymentScheduleProposalCode(item.getCode());
    }
}
