package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingEstimateViews {
    private FilingEstimateViews() {}

    public static FilingEstimateView toFilingEstimateView(FilingEstimate item) {
        return new FilingEstimateView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getReviewer(),
                Text.truncate(item.getFiscalPeriod(), 64),
                Text.truncate(item.getLocale(), 120),
                item.getSummary(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingEstimateView> toFilingEstimateViews(List<FilingEstimate> items) {
        List<FilingEstimateView> views = new ArrayList<>();
        for (FilingEstimate item : items) {
            views.add(toFilingEstimateView(item));
        }
        return views;
    }

    public static double sumFilingEstimateView(FilingEstimateView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
