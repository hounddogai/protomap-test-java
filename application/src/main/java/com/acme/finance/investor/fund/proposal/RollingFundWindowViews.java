package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingFundWindowViews {
    private RollingFundWindowViews() {}

    public static RollingFundWindowView toRollingFundWindowView(RollingFundWindow item) {
        return new RollingFundWindowView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getQuantity()),
                item.getSource(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingFundWindowView> toRollingFundWindowViews(List<RollingFundWindow> items) {
        List<RollingFundWindowView> views = new ArrayList<>();
        for (RollingFundWindow item : items) {
            views.add(toRollingFundWindowView(item));
        }
        return views;
    }

    public static double sumRollingFundWindowView(RollingFundWindowView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedQuantity + parsedFloorValue;
    }
}
