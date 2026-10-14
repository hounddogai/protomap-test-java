package com.acme.finance.taxops.withholding.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedWithholdingManifestViews {
    private BatchedWithholdingManifestViews() {}

    public static BatchedWithholdingManifestView toBatchedWithholdingManifestView(BatchedWithholdingManifest item) {
        return new BatchedWithholdingManifestView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedWithholdingManifestView> toBatchedWithholdingManifestViews(List<BatchedWithholdingManifest> items) {
        List<BatchedWithholdingManifestView> views = new ArrayList<>();
        for (BatchedWithholdingManifest item : items) {
            views.add(toBatchedWithholdingManifestView(item));
        }
        return views;
    }

    public static double sumBatchedWithholdingManifestView(BatchedWithholdingManifestView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return (double) parsedDurationMinutes + parsedDiscount + parsedPrincipal;
    }
}
