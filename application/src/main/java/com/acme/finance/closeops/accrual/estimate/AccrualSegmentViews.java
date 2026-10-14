package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualSegmentViews {
    private AccrualSegmentViews() {}

    public static AccrualSegmentView toAccrualSegmentView(AccrualSegment item) {
        return new AccrualSegmentView(
                item.getCode(),
                item.getName(),
                item.getCounterparty(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getChecksum(),
                Text.truncate(item.getEntityCode(), 40),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualSegmentView> toAccrualSegmentViews(List<AccrualSegment> items) {
        List<AccrualSegmentView> views = new ArrayList<>();
        for (AccrualSegment item : items) {
            views.add(toAccrualSegmentView(item));
        }
        return views;
    }

    public static double sumAccrualSegmentView(AccrualSegmentView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return (double) parsedVersion + (double) parsedWindowDays + (double) parsedAttempts;
    }
}
