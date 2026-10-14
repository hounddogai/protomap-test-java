package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralEntryViews {
    private CollateralEntryViews() {}

    public static CollateralEntryView toCollateralEntryView(CollateralEntry item) {
        return new CollateralEntryView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isActive()),
                item.getContactEmail(),
                Text.truncate(item.getSource(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralEntryView> toCollateralEntryViews(List<CollateralEntry> items) {
        List<CollateralEntryView> views = new ArrayList<>();
        for (CollateralEntry item : items) {
            views.add(toCollateralEntryView(item));
        }
        return views;
    }

    public static double sumCollateralEntryView(CollateralEntryView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedThreshold + parsedMinimum + (double) parsedValueDate;
    }
}
