package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendManifestViews {
    private VendorSpendManifestViews() {}

    public static VendorSpendManifestView toVendorSpendManifestView(VendorSpendManifest item) {
        return new VendorSpendManifestView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendManifestView> toVendorSpendManifestViews(List<VendorSpendManifest> items) {
        List<VendorSpendManifestView> views = new ArrayList<>();
        for (VendorSpendManifest item : items) {
            views.add(toVendorSpendManifestView(item));
        }
        return views;
    }

    public static double sumVendorSpendManifestView(VendorSpendManifestView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedRevision + (double) parsedEndsAt + parsedMaximum;
    }
}
