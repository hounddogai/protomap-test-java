package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.spendctl.receipt.score.ReceiptAgreement;
import com.acme.finance.spendctl.receipt.score.ReceiptReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitOverrideFromAgreementBridge {
    private SpendLimitOverrideFromAgreementBridge() {}

    public static Map<String, Double> summarizeReceiptAgreementsForOverride(List<ReceiptAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitOverride> deriveSpendLimitOverridesFromAgreement(List<ReceiptAgreement> items) {
        List<SpendLimitOverride> out = new ArrayList<>();
        for (ReceiptAgreement item : items) {
            SpendLimitOverride derived = SpendLimitOverrides.newSpendLimitOverride(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitSpendLimitOverride(SpendLimitOverride item) {
        return ReceiptReservationPolicies.classifyReceiptReservation(item.projectedVolume());
    }
}
