package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedForecastAuditViews {
    private CappedForecastAuditViews() {}

    public static CappedForecastAuditView toCappedForecastAuditView(CappedForecastAudit item) {
        return new CappedForecastAuditView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getVersion()),
                item.getSummary(),
                item.getChecksum(),
                Text.truncate(item.getTimezone(), 120),
                Text.truncate(item.getDescription(), 120),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getNotes(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedForecastAuditView> toCappedForecastAuditViews(List<CappedForecastAudit> items) {
        List<CappedForecastAuditView> views = new ArrayList<>();
        for (CappedForecastAudit item : items) {
            views.add(toCappedForecastAuditView(item));
        }
        return views;
    }

    public static double sumCappedForecastAuditView(CappedForecastAuditView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return (double) parsedVersion + (double) parsedCapacity + parsedInterestRate;
    }
}
