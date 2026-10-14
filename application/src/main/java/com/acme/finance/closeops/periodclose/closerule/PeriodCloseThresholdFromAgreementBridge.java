package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.closeops.periodclose.agreement.LenientPeriodCloseRulePolicies;
import com.acme.finance.closeops.periodclose.agreement.PeriodCloseAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseThresholdFromAgreementBridge {
    private PeriodCloseThresholdFromAgreementBridge() {}

    public static Map<String, Double> summarizePeriodCloseAgreementsForThreshold(List<PeriodCloseAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseThreshold> derivePeriodCloseThresholdsFromAgreement(List<PeriodCloseAgreement> items) {
        List<PeriodCloseThreshold> out = new ArrayList<>();
        for (PeriodCloseAgreement item : items) {
            PeriodCloseThreshold derived = PeriodCloseThresholds.newPeriodCloseThreshold(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double applyPeriodCloseThreshold(PeriodCloseThreshold item) {
        return LenientPeriodCloseRulePolicies.lenientPeriodCloseRuleWeight(6, true);
    }
}
