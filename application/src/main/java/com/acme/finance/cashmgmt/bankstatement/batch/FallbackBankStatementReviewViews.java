package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackBankStatementReviewViews {
    private FallbackBankStatementReviewViews() {}

    public static FallbackBankStatementReviewView toFallbackBankStatementReviewView(FallbackBankStatementReview item) {
        return new FallbackBankStatementReviewView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getSummary(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackBankStatementReviewView> toFallbackBankStatementReviewViews(List<FallbackBankStatementReview> items) {
        List<FallbackBankStatementReviewView> views = new ArrayList<>();
        for (FallbackBankStatementReview item : items) {
            views.add(toFallbackBankStatementReviewView(item));
        }
        return views;
    }

    public static double sumFallbackBankStatementReviewView(FallbackBankStatementReviewView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedEndsAt + parsedFxRate + parsedMinimum;
    }
}
