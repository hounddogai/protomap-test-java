package com.acme.finance.taxops.provision.reservation;

import com.acme.finance.taxops.filing.threshold.FilingRule;
import com.acme.finance.taxops.filing.threshold.FilingRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionReservationFromRuleBridge {
    private ProvisionReservationFromRuleBridge() {}

    public static Map<String, Double> summarizeFilingRulesForReservation(List<FilingRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionReservation> deriveProvisionReservationsFromRule(List<FilingRule> items) {
        List<ProvisionReservation> out = new ArrayList<>();
        for (FilingRule item : items) {
            ProvisionReservation derived = ProvisionReservations.newProvisionReservation(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeProvisionReservation(ProvisionReservation item) {
        return FilingRulePolicies.classifyFilingRule(item.adjustedExposure());
    }
}
