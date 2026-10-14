package com.acme.finance.revrec.standaloneprice.metric;

import com.acme.finance.revrec.billing.segment.BillingLedger;
import com.acme.finance.revrec.billing.segment.BillingSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceProposalFromLedgerBridge {
    private StandalonePriceProposalFromLedgerBridge() {}

    public static Map<String, Double> summarizeBillingLedgersForProposal(List<BillingLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceProposal> deriveStandalonePriceProposalsFromLedger(List<BillingLedger> items) {
        List<StandalonePriceProposal> out = new ArrayList<>();
        for (BillingLedger item : items) {
            StandalonePriceProposal derived = StandalonePriceProposals.newStandalonePriceProposal(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectStandalonePriceProposal(StandalonePriceProposal item) {
        return BillingSegmentPolicies.normalizeBillingSegmentCode(item.getCode());
    }
}
