package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalProvisionAdjustmentViews {
    private SeasonalProvisionAdjustmentViews() {}

    public static SeasonalProvisionAdjustmentView toSeasonalProvisionAdjustmentView(SeasonalProvisionAdjustment item) {
        return new SeasonalProvisionAdjustmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getCreatedAt()),
                item.getExternalRef(),
                Text.truncate(item.getDescription(), 120),
                item.getCategory(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalProvisionAdjustmentView> toSeasonalProvisionAdjustmentViews(List<SeasonalProvisionAdjustment> items) {
        List<SeasonalProvisionAdjustmentView> views = new ArrayList<>();
        for (SeasonalProvisionAdjustment item : items) {
            views.add(toSeasonalProvisionAdjustmentView(item));
        }
        return views;
    }

    public static double sumSeasonalProvisionAdjustmentView(SeasonalProvisionAdjustmentView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedGraceDays + (double) parsedCreatedAt + (double) parsedTenorDays;
    }
}
