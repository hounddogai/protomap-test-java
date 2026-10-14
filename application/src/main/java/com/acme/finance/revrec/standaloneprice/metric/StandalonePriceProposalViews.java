package com.acme.finance.revrec.standaloneprice.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceProposalViews {
    private StandalonePriceProposalViews() {}

    public static StandalonePriceProposalView toStandalonePriceProposalView(StandalonePriceProposal item) {
        return new StandalonePriceProposalView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceProposalView> toStandalonePriceProposalViews(List<StandalonePriceProposal> items) {
        List<StandalonePriceProposalView> views = new ArrayList<>();
        for (StandalonePriceProposal item : items) {
            views.add(toStandalonePriceProposalView(item));
        }
        return views;
    }

    public static double sumStandalonePriceProposalView(StandalonePriceProposalView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedQuantity + (double) parsedVersion + parsedApprovalLimit;
    }
}
