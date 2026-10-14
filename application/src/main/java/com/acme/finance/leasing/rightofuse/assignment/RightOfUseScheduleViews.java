package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseScheduleViews {
    private RightOfUseScheduleViews() {}

    public static RightOfUseScheduleView toRightOfUseScheduleView(RightOfUseSchedule item) {
        return new RightOfUseScheduleView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getRetries()),
                item.getLedgerCode(),
                item.getCounterparty(),
                Integer.toString(item.getQuantity()),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseScheduleView> toRightOfUseScheduleViews(List<RightOfUseSchedule> items) {
        List<RightOfUseScheduleView> views = new ArrayList<>();
        for (RightOfUseSchedule item : items) {
            views.add(toRightOfUseScheduleView(item));
        }
        return views;
    }

    public static double sumRightOfUseScheduleView(RightOfUseScheduleView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedCost = Double.parseDouble(view.costText());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return parsedBudget + parsedCost + (double) parsedRetries;
    }
}
