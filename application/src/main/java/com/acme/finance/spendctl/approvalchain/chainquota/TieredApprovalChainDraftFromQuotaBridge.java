package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.spendctl.receipt.receiptquota.CappedReceiptQuota;
import com.acme.finance.spendctl.receipt.receiptquota.CappedReceiptQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredApprovalChainDraftFromQuotaBridge {
    private TieredApprovalChainDraftFromQuotaBridge() {}

    public static Map<String, Double> summarizeCappedReceiptQuotasForDraft(List<CappedReceiptQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedReceiptQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TieredApprovalChainDraft> deriveTieredApprovalChainDraftsFromQuota(List<CappedReceiptQuota> items) {
        List<TieredApprovalChainDraft> out = new ArrayList<>();
        for (CappedReceiptQuota item : items) {
            TieredApprovalChainDraft derived = TieredApprovalChainDrafts.newTieredApprovalChainDraft(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceTieredApprovalChainDraft(TieredApprovalChainDraft item) {
        return CappedReceiptQuotaPolicies.cappedReceiptQuotaWeight(2, true);
    }
}
