package com.acme.finance.revrec.deferral.deferralestimate;

import com.acme.finance.revrec.standaloneprice.ledger.StandalonePriceLedger;
import com.acme.finance.revrec.standaloneprice.ledger.StandalonePriceLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralAssignmentFromLedgerBridge {
    private DeferralAssignmentFromLedgerBridge() {}

    public static Map<String, Double> summarizeStandalonePriceLedgersForAssignment(List<StandalonePriceLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralAssignment> deriveDeferralAssignmentsFromLedger(List<StandalonePriceLedger> items) {
        List<DeferralAssignment> out = new ArrayList<>();
        for (StandalonePriceLedger item : items) {
            DeferralAssignment derived = DeferralAssignments.newDeferralAssignment(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyDeferralAssignment(DeferralAssignment item) {
        return StandalonePriceLedgerPolicies.normalizeStandalonePriceLedgerCode(item.getCode());
    }
}
