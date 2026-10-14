package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineReviewViews {
    private CreditLineReviewViews() {}

    public static CreditLineReviewView toCreditLineReviewView(CreditLineReview item) {
        return new CreditLineReviewView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getStartsAt()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineReviewView> toCreditLineReviewViews(List<CreditLineReview> items) {
        List<CreditLineReviewView> views = new ArrayList<>();
        for (CreditLineReview item : items) {
            views.add(toCreditLineReviewView(item));
        }
        return views;
    }

    public static double sumCreditLineReviewView(CreditLineReviewView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedQuantity + (double) parsedLimit + parsedMinimum;
    }
}
