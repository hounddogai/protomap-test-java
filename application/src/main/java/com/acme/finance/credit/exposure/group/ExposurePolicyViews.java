package com.acme.finance.credit.exposure.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposurePolicyViews {
    private ExposurePolicyViews() {}

    public static ExposurePolicyView toExposurePolicyView(ExposurePolicy item) {
        return new ExposurePolicyView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getExpiresAt()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposurePolicyView> toExposurePolicyViews(List<ExposurePolicy> items) {
        List<ExposurePolicyView> views = new ArrayList<>();
        for (ExposurePolicy item : items) {
            views.add(toExposurePolicyView(item));
        }
        return views;
    }

    public static double sumExposurePolicyView(ExposurePolicyView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedTenorDays + (double) parsedExpiresAt;
    }
}
