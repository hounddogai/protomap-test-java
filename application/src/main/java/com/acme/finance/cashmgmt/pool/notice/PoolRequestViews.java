package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolRequestViews {
    private PoolRequestViews() {}

    public static PoolRequestView toPoolRequestView(PoolRequest item) {
        return new PoolRequestView(
                item.getCode(),
                item.getLabel(),
                item.getCountry(),
                item.getTitle(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getCategory(), 120),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolRequestView> toPoolRequestViews(List<PoolRequest> items) {
        List<PoolRequestView> views = new ArrayList<>();
        for (PoolRequest item : items) {
            views.add(toPoolRequestView(item));
        }
        return views;
    }

    public static double sumPoolRequestView(PoolRequestView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedBookingDate + (double) parsedTenorDays + (double) parsedBatchSize;
    }
}
