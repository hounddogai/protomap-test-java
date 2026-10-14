package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveSubmissionWindowViews {
    private AdaptiveSubmissionWindowViews() {}

    public static AdaptiveSubmissionWindowView toAdaptiveSubmissionWindowView(AdaptiveSubmissionWindow item) {
        return new AdaptiveSubmissionWindowView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 80),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getReviewer(),
                Text.truncate(item.getLedgerCode(), 120),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveSubmissionWindowView> toAdaptiveSubmissionWindowViews(List<AdaptiveSubmissionWindow> items) {
        List<AdaptiveSubmissionWindowView> views = new ArrayList<>();
        for (AdaptiveSubmissionWindow item : items) {
            views.add(toAdaptiveSubmissionWindowView(item));
        }
        return views;
    }

    public static double sumAdaptiveSubmissionWindowView(AdaptiveSubmissionWindowView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedScore + parsedMargin + (double) parsedQuantity;
    }
}
