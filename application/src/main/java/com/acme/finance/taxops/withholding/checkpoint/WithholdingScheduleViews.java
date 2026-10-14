package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingScheduleViews {
    private WithholdingScheduleViews() {}

    public static WithholdingScheduleView toWithholdingScheduleView(WithholdingSchedule item) {
        return new WithholdingScheduleView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getChecksum(), 40),
                Text.truncate(item.getCounterparty(), 120),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingScheduleView> toWithholdingScheduleViews(List<WithholdingSchedule> items) {
        List<WithholdingScheduleView> views = new ArrayList<>();
        for (WithholdingSchedule item : items) {
            views.add(toWithholdingScheduleView(item));
        }
        return views;
    }

    public static double sumWithholdingScheduleView(WithholdingScheduleView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return parsedThreshold + (double) parsedUpdatedAt + (double) parsedBookingDate;
    }
}
