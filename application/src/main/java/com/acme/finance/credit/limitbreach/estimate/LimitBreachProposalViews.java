package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachProposalViews {
    private LimitBreachProposalViews() {}

    public static LimitBreachProposalView toLimitBreachProposalView(LimitBreachProposal item) {
        return new LimitBreachProposalView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getPriority()),
                item.getRegion(),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachProposalView> toLimitBreachProposalViews(List<LimitBreachProposal> items) {
        List<LimitBreachProposalView> views = new ArrayList<>();
        for (LimitBreachProposal item : items) {
            views.add(toLimitBreachProposalView(item));
        }
        return views;
    }

    public static double sumLimitBreachProposalView(LimitBreachProposalView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedRevision + (double) parsedPriority;
    }
}
