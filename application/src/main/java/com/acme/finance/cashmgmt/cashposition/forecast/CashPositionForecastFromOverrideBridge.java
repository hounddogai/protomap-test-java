package com.acme.finance.cashmgmt.cashposition.forecast;

import com.acme.finance.cashmgmt.bankstatement.overrideitem.BankStatementOverride;
import com.acme.finance.cashmgmt.bankstatement.overrideitem.BankStatementOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionForecastFromOverrideBridge {
    private CashPositionForecastFromOverrideBridge() {}

    public static Map<String, Double> summarizeBankStatementOverridesForForecast(List<BankStatementOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BankStatementOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionForecast> deriveCashPositionForecastsFromOverride(List<BankStatementOverride> items) {
        List<CashPositionForecast> out = new ArrayList<>();
        for (BankStatementOverride item : items) {
            CashPositionForecast derived = CashPositionForecasts.newCashPositionForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planCashPositionForecast(CashPositionForecast item) {
        return BankStatementOverridePolicies.bankStatementOverrideBucket(item.netValue());
    }
}
