package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingManifestViews {
    private FilingManifestViews() {}

    public static FilingManifestView toFilingManifestView(FilingManifest item) {
        return new FilingManifestView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingManifestView> toFilingManifestViews(List<FilingManifest> items) {
        List<FilingManifestView> views = new ArrayList<>();
        for (FilingManifest item : items) {
            views.add(toFilingManifestView(item));
        }
        return views;
    }

    public static double sumFilingManifestView(FilingManifestView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedAmount + (double) parsedRetries + (double) parsedTenorDays;
    }
}
