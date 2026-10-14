package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingProposalViews {
    private RatingProposalViews() {}

    public static RatingProposalView toRatingProposalView(RatingProposal item) {
        return new RatingProposalView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isActive()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingProposalView> toRatingProposalViews(List<RatingProposal> items) {
        List<RatingProposalView> views = new ArrayList<>();
        for (RatingProposal item : items) {
            views.add(toRatingProposalView(item));
        }
        return views;
    }

    public static double sumRatingProposalView(RatingProposalView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedRatio + parsedPrincipal + (double) parsedQuantity;
    }
}
