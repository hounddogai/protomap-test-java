package com.acme.finance.investor.fund.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyFundTargetViews {
    private LegacyFundTargetViews() {}

    public static LegacyFundTargetView toLegacyFundTargetView(LegacyFundTarget item) {
        return new LegacyFundTargetView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyFundTargetView> toLegacyFundTargetViews(List<LegacyFundTarget> items) {
        List<LegacyFundTargetView> views = new ArrayList<>();
        for (LegacyFundTarget item : items) {
            views.add(toLegacyFundTargetView(item));
        }
        return views;
    }

    public static double sumLegacyFundTargetView(LegacyFundTargetView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return parsedTaxRate + parsedMaximum + parsedInterestRate;
    }
}
