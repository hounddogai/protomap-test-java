package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingFundTierViews {
    private RollingFundTierViews() {}

    public static RollingFundTierView toRollingFundTierView(RollingFundTier item) {
        return new RollingFundTierView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getLocale(),
                Text.truncate(item.getExternalRef(), 80),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getContactEmail(), 40),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingFundTierView> toRollingFundTierViews(List<RollingFundTier> items) {
        List<RollingFundTierView> views = new ArrayList<>();
        for (RollingFundTier item : items) {
            views.add(toRollingFundTierView(item));
        }
        return views;
    }

    public static double sumRollingFundTierView(RollingFundTierView view) {
        int parsedVersion = Integer.parseInt(view.version());
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedVersion + parsedExposure + parsedThreshold;
    }
}
