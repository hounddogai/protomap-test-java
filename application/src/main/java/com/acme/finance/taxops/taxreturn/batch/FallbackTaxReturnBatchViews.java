package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackTaxReturnBatchViews {
    private FallbackTaxReturnBatchViews() {}

    public static FallbackTaxReturnBatchView toFallbackTaxReturnBatchView(FallbackTaxReturnBatch item) {
        return new FallbackTaxReturnBatchView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackTaxReturnBatchView> toFallbackTaxReturnBatchViews(List<FallbackTaxReturnBatch> items) {
        List<FallbackTaxReturnBatchView> views = new ArrayList<>();
        for (FallbackTaxReturnBatch item : items) {
            views.add(toFallbackTaxReturnBatchView(item));
        }
        return views;
    }

    public static double sumFallbackTaxReturnBatchView(FallbackTaxReturnBatchView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedDiscount + parsedExposure + (double) parsedEndsAt;
    }
}
