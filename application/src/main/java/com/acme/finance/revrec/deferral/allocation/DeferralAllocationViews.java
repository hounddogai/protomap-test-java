package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralAllocationViews {
    private DeferralAllocationViews() {}

    public static DeferralAllocationView toDeferralAllocationView(DeferralAllocation item) {
        return new DeferralAllocationView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getDescription(), 40),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getRetries()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralAllocationView> toDeferralAllocationViews(List<DeferralAllocation> items) {
        List<DeferralAllocationView> views = new ArrayList<>();
        for (DeferralAllocation item : items) {
            views.add(toDeferralAllocationView(item));
        }
        return views;
    }

    public static double sumDeferralAllocationView(DeferralAllocationView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedVersion = Integer.parseInt(view.version());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return parsedTaxRate + (double) parsedVersion + (double) parsedQuantity;
    }
}
