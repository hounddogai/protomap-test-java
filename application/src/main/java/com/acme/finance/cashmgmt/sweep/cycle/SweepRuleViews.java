package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepRuleViews {
    private SweepRuleViews() {}

    public static SweepRuleView toSweepRuleView(SweepRule item) {
        return new SweepRuleView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getCounterparty(), 64),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepRuleView> toSweepRuleViews(List<SweepRule> items) {
        List<SweepRuleView> views = new ArrayList<>();
        for (SweepRule item : items) {
            views.add(toSweepRuleView(item));
        }
        return views;
    }

    public static double sumSweepRuleView(SweepRuleView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedExposure + parsedApprovalLimit + (double) parsedBookingDate;
    }
}
