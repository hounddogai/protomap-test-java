package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseEntryViews {
    private RightOfUseEntryViews() {}

    public static RightOfUseEntryView toRightOfUseEntryView(RightOfUseEntry item) {
        return new RightOfUseEntryView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Text.truncate(item.getFiscalPeriod(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getEntityCode(), 80),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getRegion(),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseEntryView> toRightOfUseEntryViews(List<RightOfUseEntry> items) {
        List<RightOfUseEntryView> views = new ArrayList<>();
        for (RightOfUseEntry item : items) {
            views.add(toRightOfUseEntryView(item));
        }
        return views;
    }

    public static double sumRightOfUseEntryView(RightOfUseEntryView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return parsedRatio + parsedMaximum + (double) parsedBookingDate;
    }
}
