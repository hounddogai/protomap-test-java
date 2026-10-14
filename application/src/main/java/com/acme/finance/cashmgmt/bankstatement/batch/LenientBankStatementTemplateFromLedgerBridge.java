package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.cashmgmt.pool.ledger.FallbackPoolLedger;
import com.acme.finance.cashmgmt.pool.ledger.LegacyPoolSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientBankStatementTemplateFromLedgerBridge {
    private LenientBankStatementTemplateFromLedgerBridge() {}

    public static Map<String, Double> summarizeFallbackPoolLedgersForTemplate(List<FallbackPoolLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackPoolLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LenientBankStatementTemplate> deriveLenientBankStatementTemplatesFromLedger(List<FallbackPoolLedger> items) {
        List<LenientBankStatementTemplate> out = new ArrayList<>();
        for (FallbackPoolLedger item : items) {
            LenientBankStatementTemplate derived = LenientBankStatementTemplates.newLenientBankStatementTemplate(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleLenientBankStatementTemplate(LenientBankStatementTemplate item) {
        return LegacyPoolSegmentPolicies.legacyPoolSegmentWeight(3, true);
    }
}
