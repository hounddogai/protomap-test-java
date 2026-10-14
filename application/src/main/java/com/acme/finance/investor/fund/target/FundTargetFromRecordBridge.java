package com.acme.finance.investor.fund.target;

import com.acme.finance.investor.fund.recorditem.FundRecord;
import com.acme.finance.investor.fund.recorditem.FundRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundTargetFromRecordBridge {
    private FundTargetFromRecordBridge() {}

    public static Map<String, Double> summarizeFundRecordsForTarget(List<FundRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<FundTarget> deriveFundTargetsFromRecord(List<FundRecord> items) {
        List<FundTarget> out = new ArrayList<>();
        for (FundRecord item : items) {
            FundTarget derived = FundTargets.newFundTarget(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double mergeFundTarget(FundTarget item) {
        return FundRecordPolicies.fundRecordWeight(9, true);
    }
}
