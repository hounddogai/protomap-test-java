package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.leasing.remeasurement.mapping.FallbackRemeasurementDigestPolicies;
import com.acme.finance.leasing.remeasurement.mapping.RollingRemeasurementMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalPaymentScheduleProposalFromMappingBridge {
    private RegionalPaymentScheduleProposalFromMappingBridge() {}

    public static Map<String, Double> summarizeRollingRemeasurementMappingsForProposal(List<RollingRemeasurementMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingRemeasurementMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalPaymentScheduleProposal> deriveRegionalPaymentScheduleProposalsFromMapping(List<RollingRemeasurementMapping> items) {
        List<RegionalPaymentScheduleProposal> out = new ArrayList<>();
        for (RollingRemeasurementMapping item : items) {
            RegionalPaymentScheduleProposal derived = RegionalPaymentScheduleProposals.newRegionalPaymentScheduleProposal(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyRegionalPaymentScheduleProposal(RegionalPaymentScheduleProposal item) {
        return FallbackRemeasurementDigestPolicies.classifyFallbackRemeasurementDigest(item.weightedVolume());
    }
}
