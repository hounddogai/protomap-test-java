package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualAmortizationDigestViews {
    private ManualAmortizationDigestViews() {}

    public static ManualAmortizationDigestView toManualAmortizationDigestView(ManualAmortizationDigest item) {
        return new ManualAmortizationDigestView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getCurrency(), 80),
                Text.truncate(item.getTimezone(), 64),
                Text.truncate(item.getCategory(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualAmortizationDigestView> toManualAmortizationDigestViews(List<ManualAmortizationDigest> items) {
        List<ManualAmortizationDigestView> views = new ArrayList<>();
        for (ManualAmortizationDigest item : items) {
            views.add(toManualAmortizationDigestView(item));
        }
        return views;
    }

    public static double sumManualAmortizationDigestView(ManualAmortizationDigestView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return parsedFloorValue + (double) parsedAttempts + parsedTaxRate;
    }
}
