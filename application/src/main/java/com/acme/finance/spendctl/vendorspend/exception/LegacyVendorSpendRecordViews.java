package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyVendorSpendRecordViews {
    private LegacyVendorSpendRecordViews() {}

    public static LegacyVendorSpendRecordView toLegacyVendorSpendRecordView(LegacyVendorSpendRecord item) {
        return new LegacyVendorSpendRecordView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getDescription(),
                Text.truncate(item.getTimezone(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyVendorSpendRecordView> toLegacyVendorSpendRecordViews(List<LegacyVendorSpendRecord> items) {
        List<LegacyVendorSpendRecordView> views = new ArrayList<>();
        for (LegacyVendorSpendRecord item : items) {
            views.add(toLegacyVendorSpendRecordView(item));
        }
        return views;
    }

    public static double sumLegacyVendorSpendRecordView(LegacyVendorSpendRecordView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return parsedMinimum + (double) parsedAttempts + parsedTaxRate;
    }
}
