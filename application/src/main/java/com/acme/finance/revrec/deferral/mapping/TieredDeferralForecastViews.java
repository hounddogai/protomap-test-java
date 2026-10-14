package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredDeferralForecastViews {
    private TieredDeferralForecastViews() {}

    public static TieredDeferralForecastView toTieredDeferralForecastView(TieredDeferralForecast item) {
        return new TieredDeferralForecastView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getLabel(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getWindowDays()),
                item.getPhone(),
                item.getOwnerId(),
                Text.truncate(item.getLedgerCode(), 80),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getValueDate()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredDeferralForecastView> toTieredDeferralForecastViews(List<TieredDeferralForecast> items) {
        List<TieredDeferralForecastView> views = new ArrayList<>();
        for (TieredDeferralForecast item : items) {
            views.add(toTieredDeferralForecastView(item));
        }
        return views;
    }

    public static double sumTieredDeferralForecastView(TieredDeferralForecastView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedBookingDate + (double) parsedWindowDays + (double) parsedExpiresAt;
    }
}
