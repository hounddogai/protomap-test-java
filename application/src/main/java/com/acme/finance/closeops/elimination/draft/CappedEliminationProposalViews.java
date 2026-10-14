package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedEliminationProposalViews {
    private CappedEliminationProposalViews() {}

    public static CappedEliminationProposalView toCappedEliminationProposalView(CappedEliminationProposal item) {
        return new CappedEliminationProposalView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedEliminationProposalView> toCappedEliminationProposalViews(List<CappedEliminationProposal> items) {
        List<CappedEliminationProposalView> views = new ArrayList<>();
        for (CappedEliminationProposal item : items) {
            views.add(toCappedEliminationProposalView(item));
        }
        return views;
    }

    public static double sumCappedEliminationProposalView(CappedEliminationProposalView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return parsedCost + (double) parsedRetries + (double) parsedUpdatedAt;
    }
}
