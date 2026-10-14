package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionBundleViews {
    private ProvisionBundleViews() {}

    public static ProvisionBundleView toProvisionBundleView(ProvisionBundle item) {
        return new ProvisionBundleView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionBundleView> toProvisionBundleViews(List<ProvisionBundle> items) {
        List<ProvisionBundleView> views = new ArrayList<>();
        for (ProvisionBundle item : items) {
            views.add(toProvisionBundleView(item));
        }
        return views;
    }

    public static double sumProvisionBundleView(ProvisionBundleView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedRate = Double.parseDouble(view.rate());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedTenorDays + parsedRate + parsedFxRate;
    }
}
