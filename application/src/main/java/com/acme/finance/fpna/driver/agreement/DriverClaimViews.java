package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverClaimViews {
    private DriverClaimViews() {}

    public static DriverClaimView toDriverClaimView(DriverClaim item) {
        return new DriverClaimView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverClaimView> toDriverClaimViews(List<DriverClaim> items) {
        List<DriverClaimView> views = new ArrayList<>();
        for (DriverClaim item : items) {
            views.add(toDriverClaimView(item));
        }
        return views;
    }

    public static double sumDriverClaimView(DriverClaimView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return parsedFloorValue + (double) parsedQuantity + (double) parsedRetries;
    }
}
