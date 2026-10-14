package com.acme.finance.closeops.journal.policy;

import com.acme.finance.closeops.accrual.notice.AccrualMilestone;
import com.acme.finance.closeops.accrual.notice.AccrualNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalJournalLedgerFromMilestoneBridge {
    private RegionalJournalLedgerFromMilestoneBridge() {}

    public static Map<String, Double> summarizeAccrualMilestonesForLedger(List<AccrualMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalJournalLedger> deriveRegionalJournalLedgersFromMilestone(List<AccrualMilestone> items) {
        List<RegionalJournalLedger> out = new ArrayList<>();
        for (AccrualMilestone item : items) {
            RegionalJournalLedger derived = RegionalJournalLedgers.newRegionalJournalLedger(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreRegionalJournalLedger(RegionalJournalLedger item) {
        return AccrualNoticePolicies.classifyAccrualNotice(item.weightedValue());
    }
}
