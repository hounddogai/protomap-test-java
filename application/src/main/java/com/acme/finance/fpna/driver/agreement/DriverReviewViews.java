package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverReviewViews {
    private DriverReviewViews() {}

    public static DriverReviewView toDriverReviewView(DriverReview item) {
        return new DriverReviewView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getEntityCode(),
                item.getUnit(),
                Text.truncate(item.getLedgerCode(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverReviewView> toDriverReviewViews(List<DriverReview> items) {
        List<DriverReviewView> views = new ArrayList<>();
        for (DriverReview item : items) {
            views.add(toDriverReviewView(item));
        }
        return views;
    }

    public static double sumDriverReviewView(DriverReviewView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return (double) parsedRetries + parsedAmount + parsedCeiling;
    }
}
