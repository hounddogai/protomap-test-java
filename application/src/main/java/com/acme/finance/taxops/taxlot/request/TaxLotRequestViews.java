package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotRequestViews {
    private TaxLotRequestViews() {}

    public static TaxLotRequestView toTaxLotRequestView(TaxLotRequest item) {
        return new TaxLotRequestView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotRequestView> toTaxLotRequestViews(List<TaxLotRequest> items) {
        List<TaxLotRequestView> views = new ArrayList<>();
        for (TaxLotRequest item : items) {
            views.add(toTaxLotRequestView(item));
        }
        return views;
    }

    public static double sumTaxLotRequestView(TaxLotRequestView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return (double) parsedExpiresAt + parsedScore + parsedThreshold;
    }
}
