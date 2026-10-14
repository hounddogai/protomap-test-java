package com.acme.finance.credit.collateral.collateralbundle;

import com.acme.finance.credit.collateral.collateralthreshold.LegacyCollateralEntry;
import com.acme.finance.credit.collateral.collateralthreshold.LegacyCollateralEntryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyCollateralRequestFromEntryBridge {
    private LegacyCollateralRequestFromEntryBridge() {}

    public static Map<String, Double> summarizeLegacyCollateralEntriesForRequest(List<LegacyCollateralEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyCollateralEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyCollateralRequest> deriveLegacyCollateralRequestsFromEntry(List<LegacyCollateralEntry> items) {
        List<LegacyCollateralRequest> out = new ArrayList<>();
        for (LegacyCollateralEntry item : items) {
            LegacyCollateralRequest derived = LegacyCollateralRequests.newLegacyCollateralRequest(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyLegacyCollateralRequest(LegacyCollateralRequest item) {
        return LegacyCollateralEntryPolicies.normalizeLegacyCollateralEntryCode(item.getCode());
    }
}
