package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingDistributionProposalViews {
    private PendingDistributionProposalViews() {}

    public static PendingDistributionProposalView toPendingDistributionProposalView(PendingDistributionProposal item) {
        return new PendingDistributionProposalView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getLimit()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingDistributionProposalView> toPendingDistributionProposalViews(List<PendingDistributionProposal> items) {
        List<PendingDistributionProposalView> views = new ArrayList<>();
        for (PendingDistributionProposal item : items) {
            views.add(toPendingDistributionProposalView(item));
        }
        return views;
    }

    public static double sumPendingDistributionProposalView(PendingDistributionProposalView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedLimit = Integer.parseInt(view.limitText());
        return (double) parsedDurationMinutes + (double) parsedLimit;
    }
}
