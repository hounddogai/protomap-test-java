package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanSlotViews {
    private HeadcountPlanSlotViews() {}

    public static HeadcountPlanSlotView toHeadcountPlanSlotView(HeadcountPlanSlot item) {
        return new HeadcountPlanSlotView(
                item.getCode(),
                item.getTitle(),
                item.getCostCenter(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isVisible()),
                item.getOwnerId(),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getSegment(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanSlotView> toHeadcountPlanSlotViews(List<HeadcountPlanSlot> items) {
        List<HeadcountPlanSlotView> views = new ArrayList<>();
        for (HeadcountPlanSlot item : items) {
            views.add(toHeadcountPlanSlotView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanSlotView(HeadcountPlanSlotView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return parsedRatio + parsedMinimum + (double) parsedBookingDate;
    }
}
