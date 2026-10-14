package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionAdjustmentViews {
    private CashPositionAdjustmentViews() {}

    public static CashPositionAdjustmentView toCashPositionAdjustmentView(CashPositionAdjustment item) {
        return new CashPositionAdjustmentView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getValueDate()),
                Text.truncate(item.getSegment(), 64),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionAdjustmentView> toCashPositionAdjustmentViews(List<CashPositionAdjustment> items) {
        List<CashPositionAdjustmentView> views = new ArrayList<>();
        for (CashPositionAdjustment item : items) {
            views.add(toCashPositionAdjustmentView(item));
        }
        return views;
    }

    public static double sumCashPositionAdjustmentView(CashPositionAdjustmentView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedPriority + parsedCost + (double) parsedSequence;
    }
}
