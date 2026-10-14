package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionItemViews {
    private PlanVersionItemViews() {}

    public static PlanVersionItemView toPlanVersionItemView(PlanVersionItem item) {
        return new PlanVersionItemView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getInvoiceRef(), 120),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PlanVersionItemView> toPlanVersionItemViews(List<PlanVersionItem> items) {
        List<PlanVersionItemView> views = new ArrayList<>();
        for (PlanVersionItem item : items) {
            views.add(toPlanVersionItemView(item));
        }
        return views;
    }

    public static double sumPlanVersionItemView(PlanVersionItemView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedMaximum + (double) parsedBookingDate + parsedFloorValue;
    }
}
