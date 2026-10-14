package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralMappingViews {
    private DeferralMappingViews() {}

    public static DeferralMappingView toDeferralMappingView(DeferralMapping item) {
        return new DeferralMappingView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getExternalRef(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralMappingView> toDeferralMappingViews(List<DeferralMapping> items) {
        List<DeferralMappingView> views = new ArrayList<>();
        for (DeferralMapping item : items) {
            views.add(toDeferralMappingView(item));
        }
        return views;
    }

    public static double sumDeferralMappingView(DeferralMappingView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedExposure = Double.parseDouble(view.exposureText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedQuantity + parsedExposure + (double) parsedUpdatedAt;
    }
}
