package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationMappingViews {
    private AllocationMappingViews() {}

    public static AllocationMappingView toAllocationMappingView(AllocationMapping item) {
        return new AllocationMappingView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getCreatedAt()),
                item.getPhone(),
                item.getChannel(),
                String.valueOf(item.isApproved()),
                item.getCounterparty(),
                item.getName(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationMappingView> toAllocationMappingViews(List<AllocationMapping> items) {
        List<AllocationMappingView> views = new ArrayList<>();
        for (AllocationMapping item : items) {
            views.add(toAllocationMappingView(item));
        }
        return views;
    }

    public static double sumAllocationMappingView(AllocationMappingView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedCreatedAt;
    }
}
