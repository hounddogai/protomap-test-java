package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackFundPreferenceViews {
    private FallbackFundPreferenceViews() {}

    public static FallbackFundPreferenceView toFallbackFundPreferenceView(FallbackFundPreference item) {
        return new FallbackFundPreferenceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getDescription(),
                item.getOwnerId(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackFundPreferenceView> toFallbackFundPreferenceViews(List<FallbackFundPreference> items) {
        List<FallbackFundPreferenceView> views = new ArrayList<>();
        for (FallbackFundPreference item : items) {
            views.add(toFallbackFundPreferenceView(item));
        }
        return views;
    }

    public static double sumFallbackFundPreferenceView(FallbackFundPreferenceView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedRatio + (double) parsedCapacity;
    }
}
