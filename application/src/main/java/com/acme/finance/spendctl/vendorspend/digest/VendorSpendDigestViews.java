package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendDigestViews {
    private VendorSpendDigestViews() {}

    public static VendorSpendDigestView toVendorSpendDigestView(VendorSpendDigest item) {
        return new VendorSpendDigestView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getExpiresAt()),
                item.getCounterparty(),
                String.valueOf(item.isVisible()),
                item.getChannel(),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VendorSpendDigestView> toVendorSpendDigestViews(List<VendorSpendDigest> items) {
        List<VendorSpendDigestView> views = new ArrayList<>();
        for (VendorSpendDigest item : items) {
            views.add(toVendorSpendDigestView(item));
        }
        return views;
    }

    public static double sumVendorSpendDigestView(VendorSpendDigestView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedExpiresAt + (double) parsedBatchSize;
    }
}
