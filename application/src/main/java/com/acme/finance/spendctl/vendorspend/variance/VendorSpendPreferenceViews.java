package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendPreferenceViews {
    private VendorSpendPreferenceViews() {}

    public static VendorSpendPreferenceView toVendorSpendPreferenceView(VendorSpendPreference item) {
        return new VendorSpendPreferenceView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getNotes(),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendPreferenceView> toVendorSpendPreferenceViews(List<VendorSpendPreference> items) {
        List<VendorSpendPreferenceView> views = new ArrayList<>();
        for (VendorSpendPreference item : items) {
            views.add(toVendorSpendPreferenceView(item));
        }
        return views;
    }

    public static double sumVendorSpendPreferenceView(VendorSpendPreferenceView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedWeight + parsedInterestRate + (double) parsedEndsAt;
    }
}
