package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalEliminationQuotaViews {
    private SeasonalEliminationQuotaViews() {}

    public static SeasonalEliminationQuotaView toSeasonalEliminationQuotaView(SeasonalEliminationQuota item) {
        return new SeasonalEliminationQuotaView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Text.truncate(item.getOwnerId(), 80),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getTimezone(), 64),
                Text.truncate(item.getUnit(), 120),
                item.getTitle(),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getPhone(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalEliminationQuotaView> toSeasonalEliminationQuotaViews(List<SeasonalEliminationQuota> items) {
        List<SeasonalEliminationQuotaView> views = new ArrayList<>();
        for (SeasonalEliminationQuota item : items) {
            views.add(toSeasonalEliminationQuotaView(item));
        }
        return views;
    }

    public static double sumSeasonalEliminationQuotaView(SeasonalEliminationQuotaView view) {
        int parsedVersion = Integer.parseInt(view.version());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedVersion + parsedFloorValue;
    }
}
