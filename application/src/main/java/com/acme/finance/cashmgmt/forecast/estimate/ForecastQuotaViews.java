package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastQuotaViews {
    private ForecastQuotaViews() {}

    public static ForecastQuotaView toForecastQuotaView(ForecastQuota item) {
        return new ForecastQuotaView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 64),
                Text.truncate(item.getLocale(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.isArchived()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastQuotaView> toForecastQuotaViews(List<ForecastQuota> items) {
        List<ForecastQuotaView> views = new ArrayList<>();
        for (ForecastQuota item : items) {
            views.add(toForecastQuotaView(item));
        }
        return views;
    }

    public static double sumForecastQuotaView(ForecastQuotaView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedApprovalLimit + parsedFloorValue;
    }
}
