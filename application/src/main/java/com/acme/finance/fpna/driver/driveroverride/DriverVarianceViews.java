package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverVarianceViews {
    private DriverVarianceViews() {}

    public static DriverVarianceView toDriverVarianceView(DriverVariance item) {
        return new DriverVarianceView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getTimezone(), 40),
                item.getLedgerCode(),
                Integer.toString(item.getTenorDays()),
                item.getLabel(),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverVarianceView> toDriverVarianceViews(List<DriverVariance> items) {
        List<DriverVarianceView> views = new ArrayList<>();
        for (DriverVariance item : items) {
            views.add(toDriverVarianceView(item));
        }
        return views;
    }

    public static double sumDriverVarianceView(DriverVarianceView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedTenorDays;
    }
}
