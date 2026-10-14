package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionAllocationViews {
    private ProvisionAllocationViews() {}

    public static ProvisionAllocationView toProvisionAllocationView(ProvisionAllocation item) {
        return new ProvisionAllocationView(
                item.getCode(),
                item.getTitle(),
                item.getCountry(),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionAllocationView> toProvisionAllocationViews(List<ProvisionAllocation> items) {
        List<ProvisionAllocationView> views = new ArrayList<>();
        for (ProvisionAllocation item : items) {
            views.add(toProvisionAllocationView(item));
        }
        return views;
    }

    public static double sumProvisionAllocationView(ProvisionAllocationView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return parsedTaxRate + (double) parsedPriority + (double) parsedValueDate;
    }
}
