package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledStatutoryReturnRecordViews {
    private ScheduledStatutoryReturnRecordViews() {}

    public static ScheduledStatutoryReturnRecordView toScheduledStatutoryReturnRecordView(ScheduledStatutoryReturnRecord item) {
        return new ScheduledStatutoryReturnRecordView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledStatutoryReturnRecordView> toScheduledStatutoryReturnRecordViews(List<ScheduledStatutoryReturnRecord> items) {
        List<ScheduledStatutoryReturnRecordView> views = new ArrayList<>();
        for (ScheduledStatutoryReturnRecord item : items) {
            views.add(toScheduledStatutoryReturnRecordView(item));
        }
        return views;
    }

    public static double sumScheduledStatutoryReturnRecordView(ScheduledStatutoryReturnRecordView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return parsedBudget + (double) parsedStartsAt;
    }
}
