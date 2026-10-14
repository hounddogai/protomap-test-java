package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictWithholdingSlotViews {
    private StrictWithholdingSlotViews() {}

    public static StrictWithholdingSlotView toStrictWithholdingSlotView(StrictWithholdingSlot item) {
        return new StrictWithholdingSlotView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictWithholdingSlotView> toStrictWithholdingSlotViews(List<StrictWithholdingSlot> items) {
        List<StrictWithholdingSlotView> views = new ArrayList<>();
        for (StrictWithholdingSlot item : items) {
            views.add(toStrictWithholdingSlotView(item));
        }
        return views;
    }

    public static double sumStrictWithholdingSlotView(StrictWithholdingSlotView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return parsedRatio + (double) parsedBookingDate + (double) parsedEndsAt;
    }
}
