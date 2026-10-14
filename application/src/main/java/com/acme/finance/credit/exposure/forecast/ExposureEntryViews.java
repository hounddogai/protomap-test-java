package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureEntryViews {
    private ExposureEntryViews() {}

    public static ExposureEntryView toExposureEntryView(ExposureEntry item) {
        return new ExposureEntryView(
                item.getCode(),
                item.getName(),
                item.getContactEmail(),
                item.getEntityCode(),
                item.getChecksum(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getGlAccount(), 80),
                Text.truncate(item.getUnit(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureEntryView> toExposureEntryViews(List<ExposureEntry> items) {
        List<ExposureEntryView> views = new ArrayList<>();
        for (ExposureEntry item : items) {
            views.add(toExposureEntryView(item));
        }
        return views;
    }

    public static double sumExposureEntryView(ExposureEntryView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedLimit = Integer.parseInt(view.limitText());
        return (double) parsedRetries + parsedInterestRate + (double) parsedLimit;
    }
}
