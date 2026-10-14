package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureOverrideViews {
    private ExposureOverrideViews() {}

    public static ExposureOverrideView toExposureOverrideView(ExposureOverride item) {
        return new ExposureOverrideView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.valueOf(item.isActive()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureOverrideView> toExposureOverrideViews(List<ExposureOverride> items) {
        List<ExposureOverrideView> views = new ArrayList<>();
        for (ExposureOverride item : items) {
            views.add(toExposureOverrideView(item));
        }
        return views;
    }

    public static double sumExposureOverrideView(ExposureOverrideView view) {
        double parsedDiscount = Double.parseDouble(view.discountText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedDiscount + (double) parsedQuantity;
    }
}
