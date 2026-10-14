package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredApprovalChainDraftViews {
    private TieredApprovalChainDraftViews() {}

    public static TieredApprovalChainDraftView toTieredApprovalChainDraftView(TieredApprovalChainDraft item) {
        return new TieredApprovalChainDraftView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getSegment(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredApprovalChainDraftView> toTieredApprovalChainDraftViews(List<TieredApprovalChainDraft> items) {
        List<TieredApprovalChainDraftView> views = new ArrayList<>();
        for (TieredApprovalChainDraft item : items) {
            views.add(toTieredApprovalChainDraftView(item));
        }
        return views;
    }

    public static double sumTieredApprovalChainDraftView(TieredApprovalChainDraftView view) {
        double parsedCost = Double.parseDouble(view.costText());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedCost + parsedBudget;
    }
}
