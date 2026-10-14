package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalFundSlotViews {
    private GlobalFundSlotViews() {}

    public static GlobalFundSlotView toGlobalFundSlotView(GlobalFundSlot item) {
        return new GlobalFundSlotView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getRegion(), 80),
                item.getNotes(),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalFundSlotView> toGlobalFundSlotViews(List<GlobalFundSlot> items) {
        List<GlobalFundSlotView> views = new ArrayList<>();
        for (GlobalFundSlot item : items) {
            views.add(toGlobalFundSlotView(item));
        }
        return views;
    }

    public static double sumGlobalFundSlotView(GlobalFundSlotView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedScore = Double.parseDouble(view.score());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedDurationMinutes + parsedScore + parsedFloorValue;
    }
}
