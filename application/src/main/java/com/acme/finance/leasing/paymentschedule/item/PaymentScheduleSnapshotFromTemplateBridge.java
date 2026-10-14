package com.acme.finance.leasing.paymentschedule.item;

import com.acme.finance.leasing.remeasurement.proposal.RemeasurementProposalPolicies;
import com.acme.finance.leasing.remeasurement.proposal.RemeasurementTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PaymentScheduleSnapshotFromTemplateBridge {
    private PaymentScheduleSnapshotFromTemplateBridge() {}

    public static Map<String, Double> summarizeRemeasurementTemplatesForSnapshot(List<RemeasurementTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PaymentScheduleSnapshot> derivePaymentScheduleSnapshotsFromTemplate(List<RemeasurementTemplate> items) {
        List<PaymentScheduleSnapshot> out = new ArrayList<>();
        for (RemeasurementTemplate item : items) {
            PaymentScheduleSnapshot derived = PaymentScheduleSnapshots.newPaymentScheduleSnapshot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergePaymentScheduleSnapshot(PaymentScheduleSnapshot item) {
        return RemeasurementProposalPolicies.normalizeRemeasurementProposalCode(item.getCode());
    }
}
