package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalAllocationViews {
    private RenewalAllocationViews() {}

    public static RenewalAllocationView toRenewalAllocationView(RenewalAllocation item) {
        return new RenewalAllocationView(
                item.getCode(),
                item.getTitle(),
                item.getCategory(),
                Integer.toString(item.getExpiresAt()),
                item.getCounterparty(),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalAllocationView> toRenewalAllocationViews(List<RenewalAllocation> items) {
        List<RenewalAllocationView> views = new ArrayList<>();
        for (RenewalAllocation item : items) {
            views.add(toRenewalAllocationView(item));
        }
        return views;
    }

    public static double sumRenewalAllocationView(RenewalAllocationView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedExpiresAt;
    }
}
