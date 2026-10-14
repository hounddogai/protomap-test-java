package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingStandalonePriceReviewViews {
    private RollingStandalonePriceReviewViews() {}

    public static RollingStandalonePriceReviewView toRollingStandalonePriceReviewView(RollingStandalonePriceReview item) {
        return new RollingStandalonePriceReviewView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Text.truncate(item.getFiscalPeriod(), 64),
                item.getUnit(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getQuantity()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingStandalonePriceReviewView> toRollingStandalonePriceReviewViews(List<RollingStandalonePriceReview> items) {
        List<RollingStandalonePriceReviewView> views = new ArrayList<>();
        for (RollingStandalonePriceReview item : items) {
            views.add(toRollingStandalonePriceReviewView(item));
        }
        return views;
    }

    public static double sumRollingStandalonePriceReviewView(RollingStandalonePriceReviewView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedVersion + parsedRate + (double) parsedQuantity;
    }
}
