package com.acme.finance.spendctl.vendorspend.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendBundleViews {
    private VendorSpendBundleViews() {}

    public static VendorSpendBundleView toVendorSpendBundleView(VendorSpendBundle item) {
        return new VendorSpendBundleView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getNotes(), 120),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendBundleView> toVendorSpendBundleViews(List<VendorSpendBundle> items) {
        List<VendorSpendBundleView> views = new ArrayList<>();
        for (VendorSpendBundle item : items) {
            views.add(toVendorSpendBundleView(item));
        }
        return views;
    }

    public static double sumVendorSpendBundleView(VendorSpendBundleView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedQuantity + parsedAmount + parsedInterestRate;
    }
}
