package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralThresholdViews {
    private DeferralThresholdViews() {}

    public static DeferralThresholdView toDeferralThresholdView(DeferralThreshold item) {
        return new DeferralThresholdView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getEntityCode(), 40),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralThresholdView> toDeferralThresholdViews(List<DeferralThreshold> items) {
        List<DeferralThresholdView> views = new ArrayList<>();
        for (DeferralThreshold item : items) {
            views.add(toDeferralThresholdView(item));
        }
        return views;
    }

    public static double sumDeferralThresholdView(DeferralThresholdView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        return parsedExposure;
    }
}
