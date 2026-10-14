package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultAllocationPolicyViews {
    private DefaultAllocationPolicyViews() {}

    public static DefaultAllocationPolicyView toDefaultAllocationPolicyView(DefaultAllocationPolicy item) {
        return new DefaultAllocationPolicyView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 64),
                item.getChecksum(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getInvoiceRef(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultAllocationPolicyView> toDefaultAllocationPolicyViews(List<DefaultAllocationPolicy> items) {
        List<DefaultAllocationPolicyView> views = new ArrayList<>();
        for (DefaultAllocationPolicy item : items) {
            views.add(toDefaultAllocationPolicyView(item));
        }
        return views;
    }

    public static double sumDefaultAllocationPolicyView(DefaultAllocationPolicyView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedRate = Double.parseDouble(view.rate());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedVersion + parsedRate + parsedFloorValue;
    }
}
