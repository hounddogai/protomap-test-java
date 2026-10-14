package com.acme.finance.regreport.statutoryreturn.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnDraftViews {
    private StatutoryReturnDraftViews() {}

    public static StatutoryReturnDraftView toStatutoryReturnDraftView(StatutoryReturnDraft item) {
        return new StatutoryReturnDraftView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnDraftView> toStatutoryReturnDraftViews(List<StatutoryReturnDraft> items) {
        List<StatutoryReturnDraftView> views = new ArrayList<>();
        for (StatutoryReturnDraft item : items) {
            views.add(toStatutoryReturnDraftView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnDraftView(StatutoryReturnDraftView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedFloorValue + (double) parsedBookingDate + parsedCeiling;
    }
}
