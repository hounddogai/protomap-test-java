package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendVarianceViews {
    private VendorSpendVarianceViews() {}

    public static VendorSpendVarianceView toVendorSpendVarianceView(VendorSpendVariance item) {
        return new VendorSpendVarianceView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getStartsAt()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendVarianceView> toVendorSpendVarianceViews(List<VendorSpendVariance> items) {
        List<VendorSpendVarianceView> views = new ArrayList<>();
        for (VendorSpendVariance item : items) {
            views.add(toVendorSpendVarianceView(item));
        }
        return views;
    }

    public static double sumVendorSpendVarianceView(VendorSpendVarianceView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedGraceDays + parsedTaxRate + (double) parsedStartsAt;
    }
}
