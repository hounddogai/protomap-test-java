package com.acme.finance.cashmgmt.bankstatement.milestone;

import com.acme.finance.cashmgmt.forecast.manifest.ForecastManifestPolicies;
import com.acme.finance.cashmgmt.forecast.manifest.ForecastRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementMilestoneFromRequestBridge {
    private BankStatementMilestoneFromRequestBridge() {}

    public static Map<String, Double> summarizeForecastRequestsForMilestone(List<ForecastRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementMilestone> deriveBankStatementMilestonesFromRequest(List<ForecastRequest> items) {
        List<BankStatementMilestone> out = new ArrayList<>();
        for (ForecastRequest item : items) {
            BankStatementMilestone derived = BankStatementMilestones.newBankStatementMilestone(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double splitBankStatementMilestone(BankStatementMilestone item) {
        return ForecastManifestPolicies.forecastManifestWeight(6, true);
    }
}
