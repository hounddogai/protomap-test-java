package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredWithholdingReviewViews {
    private TieredWithholdingReviewViews() {}

    public static TieredWithholdingReviewView toTieredWithholdingReviewView(TieredWithholdingReview item) {
        return new TieredWithholdingReviewView(
                item.getCode(),
                item.getName(),
                item.getCountry(),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredWithholdingReviewView> toTieredWithholdingReviewViews(List<TieredWithholdingReview> items) {
        List<TieredWithholdingReviewView> views = new ArrayList<>();
        for (TieredWithholdingReview item : items) {
            views.add(toTieredWithholdingReviewView(item));
        }
        return views;
    }

    public static double sumTieredWithholdingReviewView(TieredWithholdingReviewView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedTaxRate;
    }
}
