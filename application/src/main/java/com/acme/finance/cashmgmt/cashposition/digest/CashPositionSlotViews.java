package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionSlotViews {
    private CashPositionSlotViews() {}

    public static CashPositionSlotView toCashPositionSlotView(CashPositionSlot item) {
        return new CashPositionSlotView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getCountry(), 64),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getChecksum(),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionSlotView> toCashPositionSlotViews(List<CashPositionSlot> items) {
        List<CashPositionSlotView> views = new ArrayList<>();
        for (CashPositionSlot item : items) {
            views.add(toCashPositionSlotView(item));
        }
        return views;
    }

    public static double sumCashPositionSlotView(CashPositionSlotView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedBudget + parsedAmount + parsedExposure;
    }
}
