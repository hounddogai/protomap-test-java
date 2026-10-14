package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionAllocationViews {
    private CashPositionAllocationViews() {}

    public static CashPositionAllocationView toCashPositionAllocationView(CashPositionAllocation item) {
        return new CashPositionAllocationView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getTimezone(),
                item.getPhone(),
                Text.truncate(item.getCostCenter(), 64),
                item.getReviewer(),
                Text.truncate(item.getUnit(), 64),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionAllocationView> toCashPositionAllocationViews(List<CashPositionAllocation> items) {
        List<CashPositionAllocationView> views = new ArrayList<>();
        for (CashPositionAllocation item : items) {
            views.add(toCashPositionAllocationView(item));
        }
        return views;
    }

    public static double sumCashPositionAllocationView(CashPositionAllocationView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedQuantity;
    }
}
