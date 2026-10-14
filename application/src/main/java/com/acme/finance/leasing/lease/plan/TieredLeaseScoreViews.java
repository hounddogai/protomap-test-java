package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredLeaseScoreViews {
    private TieredLeaseScoreViews() {}

    public static TieredLeaseScoreView toTieredLeaseScoreView(TieredLeaseScore item) {
        return new TieredLeaseScoreView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getSummary(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredLeaseScoreView> toTieredLeaseScoreViews(List<TieredLeaseScore> items) {
        List<TieredLeaseScoreView> views = new ArrayList<>();
        for (TieredLeaseScore item : items) {
            views.add(toTieredLeaseScoreView(item));
        }
        return views;
    }

    public static double sumTieredLeaseScoreView(TieredLeaseScoreView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedCeiling + parsedRate + (double) parsedVersion;
    }
}
