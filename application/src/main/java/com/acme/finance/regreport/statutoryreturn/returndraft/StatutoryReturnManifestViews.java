package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnManifestViews {
    private StatutoryReturnManifestViews() {}

    public static StatutoryReturnManifestView toStatutoryReturnManifestView(StatutoryReturnManifest item) {
        return new StatutoryReturnManifestView(
                item.getCode(),
                item.getLabel(),
                item.getGlAccount(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnManifestView> toStatutoryReturnManifestViews(List<StatutoryReturnManifest> items) {
        List<StatutoryReturnManifestView> views = new ArrayList<>();
        for (StatutoryReturnManifest item : items) {
            views.add(toStatutoryReturnManifestView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnManifestView(StatutoryReturnManifestView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedPrincipal;
    }
}
