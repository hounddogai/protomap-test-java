package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionMetricViews {
    private CashPositionMetricViews() {}

    public static CashPositionMetricView toCashPositionMetricView(CashPositionMetric item) {
        return new CashPositionMetricView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getTitle(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionMetricView> toCashPositionMetricViews(List<CashPositionMetric> items) {
        List<CashPositionMetricView> views = new ArrayList<>();
        for (CashPositionMetric item : items) {
            views.add(toCashPositionMetricView(item));
        }
        return views;
    }

    public static double sumCashPositionMetricView(CashPositionMetricView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedDiscount + (double) parsedBookingDate;
    }
}
