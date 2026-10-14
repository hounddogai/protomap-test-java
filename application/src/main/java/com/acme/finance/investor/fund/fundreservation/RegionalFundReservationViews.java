package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalFundReservationViews {
    private RegionalFundReservationViews() {}

    public static RegionalFundReservationView toRegionalFundReservationView(RegionalFundReservation item) {
        return new RegionalFundReservationView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getTenorDays()),
                item.getLocale(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getPhone(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalFundReservationView> toRegionalFundReservationViews(List<RegionalFundReservation> items) {
        List<RegionalFundReservationView> views = new ArrayList<>();
        for (RegionalFundReservation item : items) {
            views.add(toRegionalFundReservationView(item));
        }
        return views;
    }

    public static double sumRegionalFundReservationView(RegionalFundReservationView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedLimit + (double) parsedStartsAt + (double) parsedTenorDays;
    }
}
