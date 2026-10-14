package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedCapitalCallReviewViews {
    private BatchedCapitalCallReviewViews() {}

    public static BatchedCapitalCallReviewView toBatchedCapitalCallReviewView(BatchedCapitalCallReview item) {
        return new BatchedCapitalCallReviewView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Text.truncate(item.getCategory(), 120),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedCapitalCallReviewView> toBatchedCapitalCallReviewViews(List<BatchedCapitalCallReview> items) {
        List<BatchedCapitalCallReviewView> views = new ArrayList<>();
        for (BatchedCapitalCallReview item : items) {
            views.add(toBatchedCapitalCallReviewView(item));
        }
        return views;
    }

    public static double sumBatchedCapitalCallReviewView(BatchedCapitalCallReviewView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedPrincipal;
    }
}
