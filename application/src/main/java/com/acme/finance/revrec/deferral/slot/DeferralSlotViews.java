package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralSlotViews {
    private DeferralSlotViews() {}

    public static DeferralSlotView toDeferralSlotView(DeferralSlot item) {
        return new DeferralSlotView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getSegment(), 40),
                Text.truncate(item.getUnit(), 64),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralSlotView> toDeferralSlotViews(List<DeferralSlot> items) {
        List<DeferralSlotView> views = new ArrayList<>();
        for (DeferralSlot item : items) {
            views.add(toDeferralSlotView(item));
        }
        return views;
    }

    public static double sumDeferralSlotView(DeferralSlotView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}
