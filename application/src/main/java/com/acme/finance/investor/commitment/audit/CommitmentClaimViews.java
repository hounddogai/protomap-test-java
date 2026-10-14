package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentClaimViews {
    private CommitmentClaimViews() {}

    public static CommitmentClaimView toCommitmentClaimView(CommitmentClaim item) {
        return new CommitmentClaimView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getCreatedAt()),
                item.getOwnerId(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentClaimView> toCommitmentClaimViews(List<CommitmentClaim> items) {
        List<CommitmentClaimView> views = new ArrayList<>();
        for (CommitmentClaim item : items) {
            views.add(toCommitmentClaimView(item));
        }
        return views;
    }

    public static double sumCommitmentClaimView(CommitmentClaimView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedCeiling + parsedPrincipal + (double) parsedCreatedAt;
    }
}
