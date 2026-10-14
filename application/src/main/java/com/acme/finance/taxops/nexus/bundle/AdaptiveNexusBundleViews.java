package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveNexusBundleViews {
    private AdaptiveNexusBundleViews() {}

    public static AdaptiveNexusBundleView toAdaptiveNexusBundleView(AdaptiveNexusBundle item) {
        return new AdaptiveNexusBundleView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getVersion()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getChecksum(), 120),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getOwnerId(), 120),
                Integer.toString(item.getQuantity()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveNexusBundleView> toAdaptiveNexusBundleViews(List<AdaptiveNexusBundle> items) {
        List<AdaptiveNexusBundleView> views = new ArrayList<>();
        for (AdaptiveNexusBundle item : items) {
            views.add(toAdaptiveNexusBundleView(item));
        }
        return views;
    }

    public static double sumAdaptiveNexusBundleView(AdaptiveNexusBundleView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedDiscount = Double.parseDouble(view.discountText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedVersion + parsedDiscount + (double) parsedTenorDays;
    }
}
