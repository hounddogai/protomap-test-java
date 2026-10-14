package com.acme.finance.investor.fund.ledger;

import com.acme.finance.investor.nav.draft.ScheduledNavAdjustment;
import com.acme.finance.investor.nav.draft.ScheduledNavQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundLedgerFromAdjustmentBridge {
    private FundLedgerFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeScheduledNavAdjustmentsForLedger(List<ScheduledNavAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledNavAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<FundLedger> deriveFundLedgersFromAdjustment(List<ScheduledNavAdjustment> items) {
        List<FundLedger> out = new ArrayList<>();
        for (ScheduledNavAdjustment item : items) {
            FundLedger derived = FundLedgers.newFundLedger(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignFundLedger(FundLedger item) {
        return ScheduledNavQuotaPolicies.scheduledNavQuotaBucket(item.measuredValue());
    }
}
