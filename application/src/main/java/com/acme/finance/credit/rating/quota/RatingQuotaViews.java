package com.acme.finance.credit.rating.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingQuotaViews {
    private RatingQuotaViews() {}

    public static RatingQuotaView toRatingQuotaView(RatingQuota item) {
        return new RatingQuotaView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getPriority()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingQuotaView> toRatingQuotaViews(List<RatingQuota> items) {
        List<RatingQuotaView> views = new ArrayList<>();
        for (RatingQuota item : items) {
            views.add(toRatingQuotaView(item));
        }
        return views;
    }

    public static double sumRatingQuotaView(RatingQuotaView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return (double) parsedPriority + parsedFxRate;
    }
}
