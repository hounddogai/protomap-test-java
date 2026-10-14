package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualPolicyBreachOverrideViews {
    private ManualPolicyBreachOverrideViews() {}

    public static ManualPolicyBreachOverrideView toManualPolicyBreachOverrideView(ManualPolicyBreachOverride item) {
        return new ManualPolicyBreachOverrideView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getCreatedAt()),
                item.getPhone(),
                Text.truncate(item.getCurrency(), 40),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualPolicyBreachOverrideView> toManualPolicyBreachOverrideViews(List<ManualPolicyBreachOverride> items) {
        List<ManualPolicyBreachOverrideView> views = new ArrayList<>();
        for (ManualPolicyBreachOverride item : items) {
            views.add(toManualPolicyBreachOverrideView(item));
        }
        return views;
    }

    public static double sumManualPolicyBreachOverrideView(ManualPolicyBreachOverrideView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        return (double) parsedWindowDays + parsedMaximum + (double) parsedCreatedAt;
    }
}
