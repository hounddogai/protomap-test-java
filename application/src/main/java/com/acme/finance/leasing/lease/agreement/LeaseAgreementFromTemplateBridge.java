package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.leasing.remeasurement.template.WeightedRemeasurementTemplate;
import com.acme.finance.leasing.remeasurement.template.WeightedRemeasurementTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LeaseAgreementFromTemplateBridge {
    private LeaseAgreementFromTemplateBridge() {}

    public static Map<String, Double> summarizeWeightedRemeasurementTemplatesForAgreement(List<WeightedRemeasurementTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedRemeasurementTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LeaseAgreement> deriveLeaseAgreementsFromTemplate(List<WeightedRemeasurementTemplate> items) {
        List<LeaseAgreement> out = new ArrayList<>();
        for (WeightedRemeasurementTemplate item : items) {
            LeaseAgreement derived = LeaseAgreements.newLeaseAgreement(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveLeaseAgreement(LeaseAgreement item) {
        return WeightedRemeasurementTemplatePolicies.classifyWeightedRemeasurementTemplate(item.effectiveValue());
    }
}
