package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultFilingThresholdViews {
    private DefaultFilingThresholdViews() {}

    public static DefaultFilingThresholdView toDefaultFilingThresholdView(DefaultFilingThreshold item) {
        return new DefaultFilingThresholdView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getRegion(),
                item.getReviewer(),
                Text.truncate(item.getCategory(), 64),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultFilingThresholdView> toDefaultFilingThresholdViews(List<DefaultFilingThreshold> items) {
        List<DefaultFilingThresholdView> views = new ArrayList<>();
        for (DefaultFilingThreshold item : items) {
            views.add(toDefaultFilingThresholdView(item));
        }
        return views;
    }

    public static double sumDefaultFilingThresholdView(DefaultFilingThresholdView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedSequence + parsedInterestRate + parsedPrincipal;
    }
}
