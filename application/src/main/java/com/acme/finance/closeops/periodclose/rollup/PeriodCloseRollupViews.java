package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseRollupViews {
    private PeriodCloseRollupViews() {}

    public static PeriodCloseRollupView toPeriodCloseRollupView(PeriodCloseRollup item) {
        return new PeriodCloseRollupView(
                item.getCode(),
                item.getName(),
                item.getOwnerId(),
                Text.truncate(item.getInvoiceRef(), 64),
                item.getGlAccount(),
                Integer.toString(item.getVersion()),
                item.getTitle(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseRollupView> toPeriodCloseRollupViews(List<PeriodCloseRollup> items) {
        List<PeriodCloseRollupView> views = new ArrayList<>();
        for (PeriodCloseRollup item : items) {
            views.add(toPeriodCloseRollupView(item));
        }
        return views;
    }

    public static double sumPeriodCloseRollupView(PeriodCloseRollupView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return (double) parsedVersion + (double) parsedTenorDays + (double) parsedBookingDate;
    }
}
