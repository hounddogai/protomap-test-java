package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultNexusAdjustmentViews {
    private DefaultNexusAdjustmentViews() {}

    public static DefaultNexusAdjustmentView toDefaultNexusAdjustmentView(DefaultNexusAdjustment item) {
        return new DefaultNexusAdjustmentView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                item.getUnit(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getExpiresAt()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultNexusAdjustmentView> toDefaultNexusAdjustmentViews(List<DefaultNexusAdjustment> items) {
        List<DefaultNexusAdjustmentView> views = new ArrayList<>();
        for (DefaultNexusAdjustment item : items) {
            views.add(toDefaultNexusAdjustmentView(item));
        }
        return views;
    }

    public static double sumDefaultNexusAdjustmentView(DefaultNexusAdjustmentView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedUpdatedAt + (double) parsedExpiresAt;
    }
}
