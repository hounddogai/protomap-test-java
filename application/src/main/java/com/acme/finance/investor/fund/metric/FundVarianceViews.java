package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundVarianceViews {
    private FundVarianceViews() {}

    public static FundVarianceView toFundVarianceView(FundVariance item) {
        return new FundVarianceView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getCurrency(), 64),
                Integer.toString(item.getRetries()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundVarianceView> toFundVarianceViews(List<FundVariance> items) {
        List<FundVarianceView> views = new ArrayList<>();
        for (FundVariance item : items) {
            views.add(toFundVarianceView(item));
        }
        return views;
    }

    public static double sumFundVarianceView(FundVarianceView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        int parsedRetries = Integer.parseInt(view.retriesText());
        double parsedRate = Double.parseDouble(view.rateText());
        return parsedTaxRate + (double) parsedRetries + parsedRate;
    }
}
