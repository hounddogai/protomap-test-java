package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingScheduleOverrideViews {
    private PendingScheduleOverrideViews() {}

    public static PendingScheduleOverrideView toPendingScheduleOverrideView(PendingScheduleOverride item) {
        return new PendingScheduleOverrideView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getSource(),
                Text.truncate(item.getInvoiceRef(), 120),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getTimezone(), 40),
                Integer.toString(item.getUpdatedAt()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingScheduleOverrideView> toPendingScheduleOverrideViews(List<PendingScheduleOverride> items) {
        List<PendingScheduleOverrideView> views = new ArrayList<>();
        for (PendingScheduleOverride item : items) {
            views.add(toPendingScheduleOverrideView(item));
        }
        return views;
    }

    public static double sumPendingScheduleOverrideView(PendingScheduleOverrideView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedVersion + (double) parsedRevision + (double) parsedUpdatedAt;
    }
}
