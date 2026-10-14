package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingCommitmentWindowViews {
    private PendingCommitmentWindowViews() {}

    public static PendingCommitmentWindowView toPendingCommitmentWindowView(PendingCommitmentWindow item) {
        return new PendingCommitmentWindowView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getStartsAt()),
                item.getCounterparty(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingCommitmentWindowView> toPendingCommitmentWindowViews(List<PendingCommitmentWindow> items) {
        List<PendingCommitmentWindowView> views = new ArrayList<>();
        for (PendingCommitmentWindow item : items) {
            views.add(toPendingCommitmentWindowView(item));
        }
        return views;
    }

    public static double sumPendingCommitmentWindowView(PendingCommitmentWindowView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedPrincipal + parsedMinimum + (double) parsedStartsAt;
    }
}
