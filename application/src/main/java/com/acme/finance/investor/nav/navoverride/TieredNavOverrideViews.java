package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredNavOverrideViews {
    private TieredNavOverrideViews() {}

    public static TieredNavOverrideView toTieredNavOverrideView(TieredNavOverride item) {
        return new TieredNavOverrideView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getCapacity()),
                item.getExternalRef(),
                Integer.toString(item.getStartsAt()),
                item.getCountry(),
                Text.truncate(item.getCurrency(), 64),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredNavOverrideView> toTieredNavOverrideViews(List<TieredNavOverride> items) {
        List<TieredNavOverrideView> views = new ArrayList<>();
        for (TieredNavOverride item : items) {
            views.add(toTieredNavOverrideView(item));
        }
        return views;
    }

    public static double sumTieredNavOverrideView(TieredNavOverrideView view) {
        int parsedCapacity = Integer.parseInt(view.capacityText());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedCapacity + (double) parsedStartsAt;
    }
}
