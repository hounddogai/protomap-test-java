package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyCollateralEntryViews {
    private LegacyCollateralEntryViews() {}

    public static LegacyCollateralEntryView toLegacyCollateralEntryView(LegacyCollateralEntry item) {
        return new LegacyCollateralEntryView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getRetries()),
                item.getCostCenter(),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyCollateralEntryView> toLegacyCollateralEntryViews(List<LegacyCollateralEntry> items) {
        List<LegacyCollateralEntryView> views = new ArrayList<>();
        for (LegacyCollateralEntry item : items) {
            views.add(toLegacyCollateralEntryView(item));
        }
        return views;
    }

    public static double sumLegacyCollateralEntryView(LegacyCollateralEntryView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedCapacity + (double) parsedVersion + parsedBudget;
    }
}
