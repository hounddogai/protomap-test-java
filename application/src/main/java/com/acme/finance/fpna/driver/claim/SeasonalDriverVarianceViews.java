package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalDriverVarianceViews {
    private SeasonalDriverVarianceViews() {}

    public static SeasonalDriverVarianceView toSeasonalDriverVarianceView(SeasonalDriverVariance item) {
        return new SeasonalDriverVarianceView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getExpiresAt()),
                item.getGlAccount(),
                Text.truncate(item.getRegion(), 120),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalDriverVarianceView> toSeasonalDriverVarianceViews(List<SeasonalDriverVariance> items) {
        List<SeasonalDriverVarianceView> views = new ArrayList<>();
        for (SeasonalDriverVariance item : items) {
            views.add(toSeasonalDriverVarianceView(item));
        }
        return views;
    }

    public static double sumSeasonalDriverVarianceView(SeasonalDriverVarianceView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedStartsAt + (double) parsedExpiresAt + (double) parsedVersion;
    }
}
