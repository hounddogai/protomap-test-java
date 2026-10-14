package com.acme.finance.leasing.amortization.overrideitem;

import com.acme.finance.leasing.renewal.schedule.RenewalSchedulePolicies;
import com.acme.finance.leasing.renewal.schedule.WeightedRenewalAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationOverrideFromAgreementBridge {
    private AmortizationOverrideFromAgreementBridge() {}

    public static Map<String, Double> summarizeWeightedRenewalAgreementsForOverride(List<WeightedRenewalAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedRenewalAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationOverride> deriveAmortizationOverridesFromAgreement(List<WeightedRenewalAgreement> items) {
        List<AmortizationOverride> out = new ArrayList<>();
        for (WeightedRenewalAgreement item : items) {
            AmortizationOverride derived = AmortizationOverrides.newAmortizationOverride(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreAmortizationOverride(AmortizationOverride item) {
        return RenewalSchedulePolicies.normalizeRenewalScheduleCode(item.getCode());
    }
}
