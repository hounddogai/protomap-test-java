package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveCashPositionRequestViews {
    private AdaptiveCashPositionRequestViews() {}

    public static AdaptiveCashPositionRequestView toAdaptiveCashPositionRequestView(AdaptiveCashPositionRequest item) {
        return new AdaptiveCashPositionRequestView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveCashPositionRequestView> toAdaptiveCashPositionRequestViews(List<AdaptiveCashPositionRequest> items) {
        List<AdaptiveCashPositionRequestView> views = new ArrayList<>();
        for (AdaptiveCashPositionRequest item : items) {
            views.add(toAdaptiveCashPositionRequestView(item));
        }
        return views;
    }

    public static double sumAdaptiveCashPositionRequestView(AdaptiveCashPositionRequestView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedWeight + parsedFxRate;
    }
}
