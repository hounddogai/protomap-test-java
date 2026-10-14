package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedApprovalChainClaimViews {
    private WeightedApprovalChainClaimViews() {}

    public static WeightedApprovalChainClaimView toWeightedApprovalChainClaimView(WeightedApprovalChainClaim item) {
        return new WeightedApprovalChainClaimView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.isVisible()),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedApprovalChainClaimView> toWeightedApprovalChainClaimViews(List<WeightedApprovalChainClaim> items) {
        List<WeightedApprovalChainClaimView> views = new ArrayList<>();
        for (WeightedApprovalChainClaim item : items) {
            views.add(toWeightedApprovalChainClaimView(item));
        }
        return views;
    }

    public static double sumWeightedApprovalChainClaimView(WeightedApprovalChainClaimView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedCreatedAt + parsedThreshold;
    }
}
