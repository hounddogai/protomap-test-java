package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.revrec.contract.ledger.AdaptiveContractRecordPolicies;
import com.acme.finance.revrec.contract.ledger.PrimaryContractRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalPerformanceObligationWindowFromRequestBridge {
    private GlobalPerformanceObligationWindowFromRequestBridge() {}

    public static Map<String, Double> summarizePrimaryContractRequestsForWindow(List<PrimaryContractRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryContractRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalPerformanceObligationWindow> deriveGlobalPerformanceObligationWindowsFromRequest(List<PrimaryContractRequest> items) {
        List<GlobalPerformanceObligationWindow> out = new ArrayList<>();
        for (PrimaryContractRequest item : items) {
            GlobalPerformanceObligationWindow derived = GlobalPerformanceObligationWindows.newGlobalPerformanceObligationWindow(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchGlobalPerformanceObligationWindow(GlobalPerformanceObligationWindow item) {
        return AdaptiveContractRecordPolicies.normalizeAdaptiveContractRecordCode(item.getCode());
    }
}
