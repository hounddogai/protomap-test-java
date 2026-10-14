package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionAssignmentViews {
    private CashPositionAssignmentViews() {}

    public static CashPositionAssignmentView toCashPositionAssignmentView(CashPositionAssignment item) {
        return new CashPositionAssignmentView(
                item.getCode(),
                item.getLabel(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getUnit(), 120),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getPhone(), 40),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getName(), 40),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionAssignmentView> toCashPositionAssignmentViews(List<CashPositionAssignment> items) {
        List<CashPositionAssignmentView> views = new ArrayList<>();
        for (CashPositionAssignment item : items) {
            views.add(toCashPositionAssignmentView(item));
        }
        return views;
    }

    public static double sumCashPositionAssignmentView(CashPositionAssignmentView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedFloorValue + parsedInterestRate + (double) parsedTenorDays;
    }
}
