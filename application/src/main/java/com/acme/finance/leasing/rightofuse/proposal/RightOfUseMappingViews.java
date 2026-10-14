package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseMappingViews {
    private RightOfUseMappingViews() {}

    public static RightOfUseMappingView toRightOfUseMappingView(RightOfUseMapping item) {
        return new RightOfUseMappingView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseMappingView> toRightOfUseMappingViews(List<RightOfUseMapping> items) {
        List<RightOfUseMappingView> views = new ArrayList<>();
        for (RightOfUseMapping item : items) {
            views.add(toRightOfUseMappingView(item));
        }
        return views;
    }

    public static double sumRightOfUseMappingView(RightOfUseMappingView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedFloorValue + (double) parsedStartsAt;
    }
}
