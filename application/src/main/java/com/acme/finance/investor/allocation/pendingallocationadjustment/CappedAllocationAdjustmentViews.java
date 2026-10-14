package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedAllocationAdjustmentViews {
    private CappedAllocationAdjustmentViews() {}

    public static CappedAllocationAdjustmentView toCappedAllocationAdjustmentView(CappedAllocationAdjustment item) {
        return new CappedAllocationAdjustmentView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getSequence()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedAllocationAdjustmentView> toCappedAllocationAdjustmentViews(List<CappedAllocationAdjustment> items) {
        List<CappedAllocationAdjustmentView> views = new ArrayList<>();
        for (CappedAllocationAdjustment item : items) {
            views.add(toCappedAllocationAdjustmentView(item));
        }
        return views;
    }

    public static double sumCappedAllocationAdjustmentView(CappedAllocationAdjustmentView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedDurationMinutes + (double) parsedQuantity + parsedPrincipal;
    }
}
