package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientApprovalChainSlotViews {
    private LenientApprovalChainSlotViews() {}

    public static LenientApprovalChainSlotView toLenientApprovalChainSlotView(LenientApprovalChainSlot item) {
        return new LenientApprovalChainSlotView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getWindowDays()),
                item.getCostCenter(),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientApprovalChainSlotView> toLenientApprovalChainSlotViews(List<LenientApprovalChainSlot> items) {
        List<LenientApprovalChainSlotView> views = new ArrayList<>();
        for (LenientApprovalChainSlot item : items) {
            views.add(toLenientApprovalChainSlotView(item));
        }
        return views;
    }

    public static double sumLenientApprovalChainSlotView(LenientApprovalChainSlotView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedWeight + (double) parsedWindowDays;
    }
}
