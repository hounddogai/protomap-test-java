package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualAmortizationProfileViews {
    private ManualAmortizationProfileViews() {}

    public static ManualAmortizationProfileView toManualAmortizationProfileView(ManualAmortizationProfile item) {
        return new ManualAmortizationProfileView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getSequence()),
                item.getRegion(),
                item.getExternalRef(),
                item.getTitle(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getChecksum(), 64),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualAmortizationProfileView> toManualAmortizationProfileViews(List<ManualAmortizationProfile> items) {
        List<ManualAmortizationProfileView> views = new ArrayList<>();
        for (ManualAmortizationProfile item : items) {
            views.add(toManualAmortizationProfileView(item));
        }
        return views;
    }

    public static double sumManualAmortizationProfileView(ManualAmortizationProfileView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedQuantity + (double) parsedSequence + (double) parsedRetries;
    }
}
