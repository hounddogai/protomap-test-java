package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseDraftViews {
    private RightOfUseDraftViews() {}

    public static RightOfUseDraftView toRightOfUseDraftView(RightOfUseDraft item) {
        return new RightOfUseDraftView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getValueDate()),
                item.getInvoiceRef(),
                Text.truncate(item.getCategory(), 120),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getCapacity()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseDraftView> toRightOfUseDraftViews(List<RightOfUseDraft> items) {
        List<RightOfUseDraftView> views = new ArrayList<>();
        for (RightOfUseDraft item : items) {
            views.add(toRightOfUseDraftView(item));
        }
        return views;
    }

    public static double sumRightOfUseDraftView(RightOfUseDraftView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedValueDate + (double) parsedWindowDays + (double) parsedCapacity;
    }
}
