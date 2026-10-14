package com.acme.finance.spendctl.vendorspend.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendRequestViews {
    private VendorSpendRequestViews() {}

    public static VendorSpendRequestView toVendorSpendRequestView(VendorSpendRequest item) {
        return new VendorSpendRequestView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getCreatedAt()),
                item.getSummary(),
                item.getEntityCode(),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendRequestView> toVendorSpendRequestViews(List<VendorSpendRequest> items) {
        List<VendorSpendRequestView> views = new ArrayList<>();
        for (VendorSpendRequest item : items) {
            views.add(toVendorSpendRequestView(item));
        }
        return views;
    }

    public static double sumVendorSpendRequestView(VendorSpendRequestView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedGraceDays + (double) parsedCreatedAt;
    }
}
