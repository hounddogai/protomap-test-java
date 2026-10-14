package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.closeops.accrual.notice.AccrualMilestonePolicies;
import com.acme.finance.closeops.accrual.notice.AccrualWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ConsolidationAgreementFromWindowBridge {
    private ConsolidationAgreementFromWindowBridge() {}

    public static Map<String, Double> summarizeAccrualWindowsForAgreement(List<AccrualWindow> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualWindow item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ConsolidationAgreement> deriveConsolidationAgreementsFromWindow(List<AccrualWindow> items) {
        List<ConsolidationAgreement> out = new ArrayList<>();
        for (AccrualWindow item : items) {
            ConsolidationAgreement derived = ConsolidationAgreements.newConsolidationAgreement(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateConsolidationAgreement(ConsolidationAgreement item) {
        return AccrualMilestonePolicies.classifyAccrualMilestone(item.netLoad());
    }
}
