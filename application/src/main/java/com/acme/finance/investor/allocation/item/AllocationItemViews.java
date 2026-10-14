package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationItemViews {
    private AllocationItemViews() {}

    public static AllocationItemView toAllocationItemView(AllocationItem item) {
        return new AllocationItemView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getTenorDays()),
                item.getExternalRef(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationItemView> toAllocationItemViews(List<AllocationItem> items) {
        List<AllocationItemView> views = new ArrayList<>();
        for (AllocationItem item : items) {
            views.add(toAllocationItemView(item));
        }
        return views;
    }

    public static double sumAllocationItemView(AllocationItemView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedTenorDays + (double) parsedEndsAt + (double) parsedQuantity;
    }
}
