package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUsePolicyViews {
    private RightOfUsePolicyViews() {}

    public static RightOfUsePolicyView toRightOfUsePolicyView(RightOfUsePolicy item) {
        return new RightOfUsePolicyView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getSummary(),
                item.getUnit(),
                Integer.toString(item.getBookingDate()),
                item.getRegion(),
                Text.truncate(item.getLocale(), 80),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUsePolicyView> toRightOfUsePolicyViews(List<RightOfUsePolicy> items) {
        List<RightOfUsePolicyView> views = new ArrayList<>();
        for (RightOfUsePolicy item : items) {
            views.add(toRightOfUsePolicyView(item));
        }
        return views;
    }

    public static double sumRightOfUsePolicyView(RightOfUsePolicyView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return parsedFloorValue + (double) parsedBookingDate;
    }
}
