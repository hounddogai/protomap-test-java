package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationWindowViews {
    private AllocationWindowViews() {}

    public static AllocationWindowView toAllocationWindowView(AllocationWindow item) {
        return new AllocationWindowView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getInvoiceRef(), 64),
                Integer.toString(item.getValueDate()),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationWindowView> toAllocationWindowViews(List<AllocationWindow> items) {
        List<AllocationWindowView> views = new ArrayList<>();
        for (AllocationWindow item : items) {
            views.add(toAllocationWindowView(item));
        }
        return views;
    }

    public static double sumAllocationWindowView(AllocationWindowView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedValueDate;
    }
}
