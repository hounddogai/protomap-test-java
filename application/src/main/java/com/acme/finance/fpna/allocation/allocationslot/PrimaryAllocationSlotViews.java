package com.acme.finance.fpna.allocation.allocationslot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryAllocationSlotViews {
    private PrimaryAllocationSlotViews() {}

    public static PrimaryAllocationSlotView toPrimaryAllocationSlotView(PrimaryAllocationSlot item) {
        return new PrimaryAllocationSlotView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getReviewer(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryAllocationSlotView> toPrimaryAllocationSlotViews(List<PrimaryAllocationSlot> items) {
        List<PrimaryAllocationSlotView> views = new ArrayList<>();
        for (PrimaryAllocationSlot item : items) {
            views.add(toPrimaryAllocationSlotView(item));
        }
        return views;
    }

    public static double sumPrimaryAllocationSlotView(PrimaryAllocationSlotView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedRevision + parsedRate + parsedMargin;
    }
}
