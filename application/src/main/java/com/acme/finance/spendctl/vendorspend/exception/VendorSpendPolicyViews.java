package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendPolicyViews {
    private VendorSpendPolicyViews() {}

    public static VendorSpendPolicyView toVendorSpendPolicyView(VendorSpendPolicy item) {
        return new VendorSpendPolicyView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Text.truncate(item.getReviewer(), 120),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendPolicyView> toVendorSpendPolicyViews(List<VendorSpendPolicy> items) {
        List<VendorSpendPolicyView> views = new ArrayList<>();
        for (VendorSpendPolicy item : items) {
            views.add(toVendorSpendPolicyView(item));
        }
        return views;
    }

    public static double sumVendorSpendPolicyView(VendorSpendPolicyView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedTenorDays + (double) parsedUpdatedAt + parsedWeight;
    }
}
