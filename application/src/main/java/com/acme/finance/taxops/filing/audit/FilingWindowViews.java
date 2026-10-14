package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingWindowViews {
    private FilingWindowViews() {}

    public static FilingWindowView toFilingWindowView(FilingWindow item) {
        return new FilingWindowView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getName(),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getFiscalPeriod(), 80),
                Text.truncate(item.getOwnerId(), 64),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingWindowView> toFilingWindowViews(List<FilingWindow> items) {
        List<FilingWindowView> views = new ArrayList<>();
        for (FilingWindow item : items) {
            views.add(toFilingWindowView(item));
        }
        return views;
    }

    public static double sumFilingWindowView(FilingWindowView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedInterestRate + (double) parsedEndsAt + parsedRate;
    }
}
