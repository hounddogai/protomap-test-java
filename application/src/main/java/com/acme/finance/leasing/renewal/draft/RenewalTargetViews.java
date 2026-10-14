package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalTargetViews {
    private RenewalTargetViews() {}

    public static RenewalTargetView toRenewalTargetView(RenewalTarget item) {
        return new RenewalTargetView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getExpiresAt()),
                item.getSummary(),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getNotes(), 120),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalTargetView> toRenewalTargetViews(List<RenewalTarget> items) {
        List<RenewalTargetView> views = new ArrayList<>();
        for (RenewalTarget item : items) {
            views.add(toRenewalTargetView(item));
        }
        return views;
    }

    public static double sumRenewalTargetView(RenewalTargetView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedInterestRate + (double) parsedExpiresAt + (double) parsedSequence;
    }
}
