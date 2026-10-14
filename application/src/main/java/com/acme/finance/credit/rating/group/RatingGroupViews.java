package com.acme.finance.credit.rating.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingGroupViews {
    private RatingGroupViews() {}

    public static RatingGroupView toRatingGroupView(RatingGroup item) {
        return new RatingGroupView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getContactEmail(),
                item.getGlAccount(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getUnit(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingGroupView> toRatingGroupViews(List<RatingGroup> items) {
        List<RatingGroupView> views = new ArrayList<>();
        for (RatingGroup item : items) {
            views.add(toRatingGroupView(item));
        }
        return views;
    }

    public static double sumRatingGroupView(RatingGroupView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedWindowDays + parsedFloorValue + parsedTaxRate;
    }
}
