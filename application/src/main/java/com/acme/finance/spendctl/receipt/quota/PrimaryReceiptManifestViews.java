package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryReceiptManifestViews {
    private PrimaryReceiptManifestViews() {}

    public static PrimaryReceiptManifestView toPrimaryReceiptManifestView(PrimaryReceiptManifest item) {
        return new PrimaryReceiptManifestView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Text.truncate(item.getChecksum(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryReceiptManifestView> toPrimaryReceiptManifestViews(List<PrimaryReceiptManifest> items) {
        List<PrimaryReceiptManifestView> views = new ArrayList<>();
        for (PrimaryReceiptManifest item : items) {
            views.add(toPrimaryReceiptManifestView(item));
        }
        return views;
    }

    public static double sumPrimaryReceiptManifestView(PrimaryReceiptManifestView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedMaximum;
    }
}
