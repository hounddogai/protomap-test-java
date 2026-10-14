package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedCreditLineManifestViews {
    private WeightedCreditLineManifestViews() {}

    public static WeightedCreditLineManifestView toWeightedCreditLineManifestView(WeightedCreditLineManifest item) {
        return new WeightedCreditLineManifestView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getCurrency(), 40),
                String.valueOf(item.isApproved()),
                item.getLabel(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedCreditLineManifestView> toWeightedCreditLineManifestViews(List<WeightedCreditLineManifest> items) {
        List<WeightedCreditLineManifestView> views = new ArrayList<>();
        for (WeightedCreditLineManifest item : items) {
            views.add(toWeightedCreditLineManifestView(item));
        }
        return views;
    }

    public static double sumWeightedCreditLineManifestView(WeightedCreditLineManifestView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedQuantity;
    }
}
