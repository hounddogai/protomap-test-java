package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallScheduleViews {
    private CapitalCallScheduleViews() {}

    public static CapitalCallScheduleView toCapitalCallScheduleView(CapitalCallSchedule item) {
        return new CapitalCallScheduleView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getSummary(), 80),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getFiscalPeriod(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallScheduleView> toCapitalCallScheduleViews(List<CapitalCallSchedule> items) {
        List<CapitalCallScheduleView> views = new ArrayList<>();
        for (CapitalCallSchedule item : items) {
            views.add(toCapitalCallScheduleView(item));
        }
        return views;
    }

    public static double sumCapitalCallScheduleView(CapitalCallScheduleView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedApprovalLimit + parsedMinimum + parsedExposure;
    }
}
