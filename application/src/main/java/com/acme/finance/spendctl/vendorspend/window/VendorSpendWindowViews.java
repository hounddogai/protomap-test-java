package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendWindowViews {
    private VendorSpendWindowViews() {}

    public static VendorSpendWindowView toVendorSpendWindowView(VendorSpendWindow item) {
        return new VendorSpendWindowView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 40),
                Text.truncate(item.getCostCenter(), 40),
                Integer.toString(item.getTenorDays()),
                item.getLabel(),
                Integer.toString(item.getUpdatedAt()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendWindowView> toVendorSpendWindowViews(List<VendorSpendWindow> items) {
        List<VendorSpendWindowView> views = new ArrayList<>();
        for (VendorSpendWindow item : items) {
            views.add(toVendorSpendWindowView(item));
        }
        return views;
    }

    public static double sumVendorSpendWindowView(VendorSpendWindowView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedTenorDays + (double) parsedUpdatedAt + parsedExposure;
    }
}
