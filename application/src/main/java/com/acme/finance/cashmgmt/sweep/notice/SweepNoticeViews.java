package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepNoticeViews {
    private SweepNoticeViews() {}

    public static SweepNoticeView toSweepNoticeView(SweepNotice item) {
        return new SweepNoticeView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getContactEmail(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepNoticeView> toSweepNoticeViews(List<SweepNotice> items) {
        List<SweepNoticeView> views = new ArrayList<>();
        for (SweepNotice item : items) {
            views.add(toSweepNoticeView(item));
        }
        return views;
    }

    public static double sumSweepNoticeView(SweepNoticeView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedBudget + parsedFloorValue;
    }
}
