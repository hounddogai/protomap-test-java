package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseSlotViews {
    private RightOfUseSlotViews() {}

    public static RightOfUseSlotView toRightOfUseSlotView(RightOfUseSlot item) {
        return new RightOfUseSlotView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseSlotView> toRightOfUseSlotViews(List<RightOfUseSlot> items) {
        List<RightOfUseSlotView> views = new ArrayList<>();
        for (RightOfUseSlot item : items) {
            views.add(toRightOfUseSlotView(item));
        }
        return views;
    }

    public static double sumRightOfUseSlotView(RightOfUseSlotView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedCost = Double.parseDouble(view.costText());
        double parsedMargin = Double.parseDouble(view.marginText());
        return (double) parsedBatchSize + parsedCost + parsedMargin;
    }
}
