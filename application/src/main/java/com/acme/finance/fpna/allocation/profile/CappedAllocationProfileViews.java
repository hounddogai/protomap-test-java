package com.acme.finance.fpna.allocation.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedAllocationProfileViews {
    private CappedAllocationProfileViews() {}

    public static CappedAllocationProfileView toCappedAllocationProfileView(CappedAllocationProfile item) {
        return new CappedAllocationProfileView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getStartsAt()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedAllocationProfileView> toCappedAllocationProfileViews(List<CappedAllocationProfile> items) {
        List<CappedAllocationProfileView> views = new ArrayList<>();
        for (CappedAllocationProfile item : items) {
            views.add(toCappedAllocationProfileView(item));
        }
        return views;
    }

    public static double sumCappedAllocationProfileView(CappedAllocationProfileView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedStartsAt + parsedFloorValue;
    }
}
