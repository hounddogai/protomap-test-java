package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingVarianceDraftViews {
    private RollingVarianceDraftViews() {}

    public static RollingVarianceDraftView toRollingVarianceDraftView(RollingVarianceDraft item) {
        return new RollingVarianceDraftView(
                item.getCode(),
                item.getName(),
                item.getFiscalPeriod(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getUnit(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getDescription(), 120),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingVarianceDraftView> toRollingVarianceDraftViews(List<RollingVarianceDraft> items) {
        List<RollingVarianceDraftView> views = new ArrayList<>();
        for (RollingVarianceDraft item : items) {
            views.add(toRollingVarianceDraftView(item));
        }
        return views;
    }

    public static double sumRollingVarianceDraftView(RollingVarianceDraftView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedCost = Double.parseDouble(view.costText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedRevision + parsedCost + (double) parsedCreatedAt;
    }
}
