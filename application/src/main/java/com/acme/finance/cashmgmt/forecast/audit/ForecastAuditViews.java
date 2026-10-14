package com.acme.finance.cashmgmt.forecast.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastAuditViews {
    private ForecastAuditViews() {}

    public static ForecastAuditView toForecastAuditView(ForecastAudit item) {
        return new ForecastAuditView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getChecksum(),
                item.getTimezone(),
                Integer.toString(item.getEndsAt()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastAuditView> toForecastAuditViews(List<ForecastAudit> items) {
        List<ForecastAuditView> views = new ArrayList<>();
        for (ForecastAudit item : items) {
            views.add(toForecastAuditView(item));
        }
        return views;
    }

    public static double sumForecastAuditView(ForecastAuditView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return (double) parsedEndsAt + parsedAmount + (double) parsedValueDate;
    }
}
