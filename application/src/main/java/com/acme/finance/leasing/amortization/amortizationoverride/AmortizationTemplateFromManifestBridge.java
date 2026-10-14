package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.leasing.paymentschedule.request.PaymentScheduleManifest;
import com.acme.finance.leasing.paymentschedule.request.PaymentScheduleManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationTemplateFromManifestBridge {
    private AmortizationTemplateFromManifestBridge() {}

    public static Map<String, Double> summarizePaymentScheduleManifestsForTemplate(List<PaymentScheduleManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PaymentScheduleManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationTemplate> deriveAmortizationTemplatesFromManifest(List<PaymentScheduleManifest> items) {
        List<AmortizationTemplate> out = new ArrayList<>();
        for (PaymentScheduleManifest item : items) {
            AmortizationTemplate derived = AmortizationTemplates.newAmortizationTemplate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceAmortizationTemplate(AmortizationTemplate item) {
        return PaymentScheduleManifestPolicies.paymentScheduleManifestBucket(item.measuredValue());
    }
}
