package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingProvisionPreferenceViews {
    private RollingProvisionPreferenceViews() {}

    public static RollingProvisionPreferenceView toRollingProvisionPreferenceView(RollingProvisionPreference item) {
        return new RollingProvisionPreferenceView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingProvisionPreferenceView> toRollingProvisionPreferenceViews(List<RollingProvisionPreference> items) {
        List<RollingProvisionPreferenceView> views = new ArrayList<>();
        for (RollingProvisionPreference item : items) {
            views.add(toRollingProvisionPreferenceView(item));
        }
        return views;
    }

    public static double sumRollingProvisionPreferenceView(RollingProvisionPreferenceView view) {
        int parsedCapacity = Integer.parseInt(view.capacityText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedCapacity + parsedCeiling + parsedPrincipal;
    }
}
