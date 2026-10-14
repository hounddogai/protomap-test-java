package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualSummaryViews {
    private AccrualSummaryViews() {}

    public static AccrualSummaryView toAccrualSummaryView(AccrualSummary item) {
        return new AccrualSummaryView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getSequence()),
                item.getOwnerId(),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getPhone(), 64),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getCountry(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualSummaryView> toAccrualSummaryViews(List<AccrualSummary> items) {
        List<AccrualSummaryView> views = new ArrayList<>();
        for (AccrualSummary item : items) {
            views.add(toAccrualSummaryView(item));
        }
        return views;
    }

    public static double sumAccrualSummaryView(AccrualSummaryView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedRatio = Double.parseDouble(view.ratioText());
        return (double) parsedSequence + (double) parsedTenorDays + parsedRatio;
    }
}
