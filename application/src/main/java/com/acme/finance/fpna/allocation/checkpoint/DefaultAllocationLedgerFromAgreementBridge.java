package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.fpna.variance.template.CappedVarianceTemplatePolicies;
import com.acme.finance.fpna.variance.template.RegionalVarianceAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultAllocationLedgerFromAgreementBridge {
    private DefaultAllocationLedgerFromAgreementBridge() {}

    public static Map<String, Double> summarizeRegionalVarianceAgreementsForLedger(List<RegionalVarianceAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalVarianceAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultAllocationLedger> deriveDefaultAllocationLedgersFromAgreement(List<RegionalVarianceAgreement> items) {
        List<DefaultAllocationLedger> out = new ArrayList<>();
        for (RegionalVarianceAgreement item : items) {
            DefaultAllocationLedger derived = DefaultAllocationLedgers.newDefaultAllocationLedger(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileDefaultAllocationLedger(DefaultAllocationLedger item) {
        return CappedVarianceTemplatePolicies.cappedVarianceTemplateBucket(item.adjustedVolume());
    }
}
