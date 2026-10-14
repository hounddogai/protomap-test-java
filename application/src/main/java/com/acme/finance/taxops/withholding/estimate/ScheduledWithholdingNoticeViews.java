package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledWithholdingNoticeViews {
    private ScheduledWithholdingNoticeViews() {}

    public static ScheduledWithholdingNoticeView toScheduledWithholdingNoticeView(ScheduledWithholdingNotice item) {
        return new ScheduledWithholdingNoticeView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getContactEmail(), 40),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledWithholdingNoticeView> toScheduledWithholdingNoticeViews(List<ScheduledWithholdingNotice> items) {
        List<ScheduledWithholdingNoticeView> views = new ArrayList<>();
        for (ScheduledWithholdingNotice item : items) {
            views.add(toScheduledWithholdingNoticeView(item));
        }
        return views;
    }

    public static double sumScheduledWithholdingNoticeView(ScheduledWithholdingNoticeView view) {
        double parsedCost = Double.parseDouble(view.costText());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedCost + (double) parsedSequence + parsedFloorValue;
    }
}
