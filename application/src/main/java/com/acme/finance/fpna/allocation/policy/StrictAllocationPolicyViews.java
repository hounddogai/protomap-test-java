package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictAllocationPolicyViews {
    private StrictAllocationPolicyViews() {}

    public static StrictAllocationPolicyView toStrictAllocationPolicyView(StrictAllocationPolicy item) {
        return new StrictAllocationPolicyView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Text.truncate(item.getLabel(), 120),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictAllocationPolicyView> toStrictAllocationPolicyViews(List<StrictAllocationPolicy> items) {
        List<StrictAllocationPolicyView> views = new ArrayList<>();
        for (StrictAllocationPolicy item : items) {
            views.add(toStrictAllocationPolicyView(item));
        }
        return views;
    }

    public static double sumStrictAllocationPolicyView(StrictAllocationPolicyView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedQuantity + parsedExposure + parsedDiscount;
    }
}
