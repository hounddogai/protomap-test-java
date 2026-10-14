package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceSlotViews {
    private VarianceSlotViews() {}

    public static VarianceSlotView toVarianceSlotView(VarianceSlot item) {
        return new VarianceSlotView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getLedgerCode(), 40),
                Text.truncate(item.getDescription(), 64),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceSlotView> toVarianceSlotViews(List<VarianceSlot> items) {
        List<VarianceSlotView> views = new ArrayList<>();
        for (VarianceSlot item : items) {
            views.add(toVarianceSlotView(item));
        }
        return views;
    }

    public static double sumVarianceSlotView(VarianceSlotView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return (double) parsedVersion + (double) parsedUpdatedAt;
    }
}
