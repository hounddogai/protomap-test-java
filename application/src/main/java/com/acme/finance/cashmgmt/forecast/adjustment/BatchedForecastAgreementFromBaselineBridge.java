package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.cashmgmt.bankstatement.overrideitem.BankStatementBaseline;
import com.acme.finance.cashmgmt.bankstatement.overrideitem.BankStatementOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedForecastAgreementFromBaselineBridge {
    private BatchedForecastAgreementFromBaselineBridge() {}

    public static Map<String, Double> summarizeBankStatementBaselinesForAgreement(List<BankStatementBaseline> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BankStatementBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedForecastAgreement> deriveBatchedForecastAgreementsFromBaseline(List<BankStatementBaseline> items) {
        List<BatchedForecastAgreement> out = new ArrayList<>();
        for (BankStatementBaseline item : items) {
            BatchedForecastAgreement derived = BatchedForecastAgreements.newBatchedForecastAgreement(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileBatchedForecastAgreement(BatchedForecastAgreement item) {
        return BankStatementOverridePolicies.bankStatementOverrideBucket(item.projectedValue());
    }
}
