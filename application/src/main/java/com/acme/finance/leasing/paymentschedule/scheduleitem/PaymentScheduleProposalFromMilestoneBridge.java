package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.leasing.renewal.policy.RenewalEstimatePolicies;
import com.acme.finance.leasing.renewal.policy.RollingRenewalMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleProposalFromMilestoneBridge {
    private PaymentScheduleProposalFromMilestoneBridge() {}

    public static Map<String, Double> summarizeRollingRenewalMilestonesForProposal(List<RollingRenewalMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingRenewalMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleProposal> derivePaymentScheduleProposalsFromMilestone(List<RollingRenewalMilestone> items) {
        List<PaymentScheduleProposal> out = new ArrayList<>();
        for (RollingRenewalMilestone item : items) {
            PaymentScheduleProposal derived = PaymentScheduleProposals.newPaymentScheduleProposal(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizePaymentScheduleProposal(PaymentScheduleProposal item) {
        return RenewalEstimatePolicies.normalizeRenewalEstimateCode(item.getCode());
    }
}
