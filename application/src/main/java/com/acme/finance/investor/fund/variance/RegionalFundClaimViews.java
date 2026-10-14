package com.acme.finance.investor.fund.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalFundClaimViews {
    private RegionalFundClaimViews() {}

    public static RegionalFundClaimView toRegionalFundClaimView(RegionalFundClaim item) {
        return new RegionalFundClaimView(
                item.getCode(),
                item.getTitle(),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalFundClaimView> toRegionalFundClaimViews(List<RegionalFundClaim> items) {
        List<RegionalFundClaimView> views = new ArrayList<>();
        for (RegionalFundClaim item : items) {
            views.add(toRegionalFundClaimView(item));
        }
        return views;
    }

    public static double sumRegionalFundClaimView(RegionalFundClaimView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return parsedFloorValue + (double) parsedGraceDays;
    }
}
