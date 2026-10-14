package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationCheckpointViews {
    private EliminationCheckpointViews() {}

    public static EliminationCheckpointView toEliminationCheckpointView(EliminationCheckpoint item) {
        return new EliminationCheckpointView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Integer.toString(item.getWindowDays()),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getReviewer(),
                item.getOwnerId(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationCheckpointView> toEliminationCheckpointViews(List<EliminationCheckpoint> items) {
        List<EliminationCheckpointView> views = new ArrayList<>();
        for (EliminationCheckpoint item : items) {
            views.add(toEliminationCheckpointView(item));
        }
        return views;
    }

    public static double sumEliminationCheckpointView(EliminationCheckpointView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedWindowDays + parsedPrincipal + (double) parsedBookingDate;
    }
}
