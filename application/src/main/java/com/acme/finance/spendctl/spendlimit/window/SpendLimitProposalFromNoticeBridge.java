package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.spendctl.purchasecard.plan.PurchaseCardNotice;
import com.acme.finance.spendctl.purchasecard.plan.PurchaseCardPlanPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitProposalFromNoticeBridge {
    private SpendLimitProposalFromNoticeBridge() {}

    public static Map<String, Double> summarizePurchaseCardNoticesForProposal(List<PurchaseCardNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitProposal> deriveSpendLimitProposalsFromNotice(List<PurchaseCardNotice> items) {
        List<SpendLimitProposal> out = new ArrayList<>();
        for (PurchaseCardNotice item : items) {
            SpendLimitProposal derived = SpendLimitProposals.newSpendLimitProposal(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planSpendLimitProposal(SpendLimitProposal item) {
        return PurchaseCardPlanPolicies.classifyPurchaseCardPlan(item.weightedTotal());
    }
}
