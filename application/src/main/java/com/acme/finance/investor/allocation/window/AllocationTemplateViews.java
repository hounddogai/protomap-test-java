package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationTemplateViews {
    private AllocationTemplateViews() {}

    public static AllocationTemplateView toAllocationTemplateView(AllocationTemplate item) {
        return new AllocationTemplateView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getSegment(),
                item.getEntityCode(),
                Text.truncate(item.getCostCenter(), 80),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationTemplateView> toAllocationTemplateViews(List<AllocationTemplate> items) {
        List<AllocationTemplateView> views = new ArrayList<>();
        for (AllocationTemplate item : items) {
            views.add(toAllocationTemplateView(item));
        }
        return views;
    }

    public static double sumAllocationTemplateView(AllocationTemplateView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
