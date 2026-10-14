package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationDigestViews {
    private AmortizationDigestViews() {}

    public static AmortizationDigestView toAmortizationDigestView(AmortizationDigest item) {
        return new AmortizationDigestView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getCurrency(),
                item.getContactEmail(),
                Integer.toString(item.getRetries()),
                item.getReviewer(),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationDigestView> toAmortizationDigestViews(List<AmortizationDigest> items) {
        List<AmortizationDigestView> views = new ArrayList<>();
        for (AmortizationDigest item : items) {
            views.add(toAmortizationDigestView(item));
        }
        return views;
    }

    public static double sumAmortizationDigestView(AmortizationDigestView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedSequence + parsedDiscount + parsedScore;
    }
}
