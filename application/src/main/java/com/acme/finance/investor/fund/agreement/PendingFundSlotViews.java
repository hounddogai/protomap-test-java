package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingFundSlotViews {
    private PendingFundSlotViews() {}

    public static PendingFundSlotView toPendingFundSlotView(PendingFundSlot item) {
        return new PendingFundSlotView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getSource(),
                item.getTimezone(),
                Integer.toString(item.getBookingDate()),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingFundSlotView> toPendingFundSlotViews(List<PendingFundSlot> items) {
        List<PendingFundSlotView> views = new ArrayList<>();
        for (PendingFundSlot item : items) {
            views.add(toPendingFundSlotView(item));
        }
        return views;
    }

    public static double sumPendingFundSlotView(PendingFundSlotView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedCeiling + (double) parsedBookingDate;
    }
}
