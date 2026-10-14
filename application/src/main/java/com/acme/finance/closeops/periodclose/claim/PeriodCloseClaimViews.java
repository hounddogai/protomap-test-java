package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseClaimViews {
    private PeriodCloseClaimViews() {}

    public static PeriodCloseClaimView toPeriodCloseClaimView(PeriodCloseClaim item) {
        return new PeriodCloseClaimView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseClaimView> toPeriodCloseClaimViews(List<PeriodCloseClaim> items) {
        List<PeriodCloseClaimView> views = new ArrayList<>();
        for (PeriodCloseClaim item : items) {
            views.add(toPeriodCloseClaimView(item));
        }
        return views;
    }

    public static double sumPeriodCloseClaimView(PeriodCloseClaimView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedExpiresAt + (double) parsedWindowDays + parsedFloorValue;
    }
}
