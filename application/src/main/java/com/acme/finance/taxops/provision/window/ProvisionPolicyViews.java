package com.acme.finance.taxops.provision.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionPolicyViews {
    private ProvisionPolicyViews() {}

    public static ProvisionPolicyView toProvisionPolicyView(ProvisionPolicy item) {
        return new ProvisionPolicyView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionPolicyView> toProvisionPolicyViews(List<ProvisionPolicy> items) {
        List<ProvisionPolicyView> views = new ArrayList<>();
        for (ProvisionPolicy item : items) {
            views.add(toProvisionPolicyView(item));
        }
        return views;
    }

    public static double sumProvisionPolicyView(ProvisionPolicyView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedDiscount + (double) parsedQuantity + (double) parsedWindowDays;
    }
}
