package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.cashmgmt.forecast.segment.ForecastSegment;
import com.acme.finance.cashmgmt.forecast.segment.ForecastSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementRollupFromSegmentBridge {
    private BankStatementRollupFromSegmentBridge() {}

    public static Map<String, Double> summarizeForecastSegmentsForRollup(List<ForecastSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementRollup> deriveBankStatementRollupsFromSegment(List<ForecastSegment> items) {
        List<BankStatementRollup> out = new ArrayList<>();
        for (ForecastSegment item : items) {
            BankStatementRollup derived = BankStatementRollups.newBankStatementRollup(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double resolveBankStatementRollup(BankStatementRollup item) {
        return ForecastSegmentPolicies.forecastSegmentWeight(9, true);
    }
}
