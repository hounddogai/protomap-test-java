package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendSnapshotViews {
    private VendorSpendSnapshotViews() {}

    public static VendorSpendSnapshotView toVendorSpendSnapshotView(VendorSpendSnapshot item) {
        return new VendorSpendSnapshotView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getDescription(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getInvoiceRef(), 40),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendSnapshotView> toVendorSpendSnapshotViews(List<VendorSpendSnapshot> items) {
        List<VendorSpendSnapshotView> views = new ArrayList<>();
        for (VendorSpendSnapshot item : items) {
            views.add(toVendorSpendSnapshotView(item));
        }
        return views;
    }

    public static double sumVendorSpendSnapshotView(VendorSpendSnapshotView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedRate + (double) parsedVersion + parsedMaximum;
    }
}
