package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalConsolidationPreferenceViews {
    private RegionalConsolidationPreferenceViews() {}

    public static RegionalConsolidationPreferenceView toRegionalConsolidationPreferenceView(RegionalConsolidationPreference item) {
        return new RegionalConsolidationPreferenceView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getSegment(),
                Text.truncate(item.getCountry(), 80),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalConsolidationPreferenceView> toRegionalConsolidationPreferenceViews(List<RegionalConsolidationPreference> items) {
        List<RegionalConsolidationPreferenceView> views = new ArrayList<>();
        for (RegionalConsolidationPreference item : items) {
            views.add(toRegionalConsolidationPreferenceView(item));
        }
        return views;
    }

    public static double sumRegionalConsolidationPreferenceView(RegionalConsolidationPreferenceView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return parsedRate + (double) parsedCapacity + parsedInterestRate;
    }
}
