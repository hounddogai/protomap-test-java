package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverManifestViews {
    private DriverManifestViews() {}

    public static DriverManifestView toDriverManifestView(DriverManifest item) {
        return new DriverManifestView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getRevision()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getSummary(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverManifestView> toDriverManifestViews(List<DriverManifest> items) {
        List<DriverManifestView> views = new ArrayList<>();
        for (DriverManifest item : items) {
            views.add(toDriverManifestView(item));
        }
        return views;
    }

    public static double sumDriverManifestView(DriverManifestView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedRate = Double.parseDouble(view.rateText());
        return (double) parsedRevision + parsedRate;
    }
}
