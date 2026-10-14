package com.acme.finance.cashmgmt.cashposition.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionOverrideViews {
    private CashPositionOverrideViews() {}

    public static CashPositionOverrideView toCashPositionOverrideView(CashPositionOverride item) {
        return new CashPositionOverrideView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getSummary(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionOverrideView> toCashPositionOverrideViews(List<CashPositionOverride> items) {
        List<CashPositionOverrideView> views = new ArrayList<>();
        for (CashPositionOverride item : items) {
            views.add(toCashPositionOverrideView(item));
        }
        return views;
    }

    public static double sumCashPositionOverrideView(CashPositionOverrideView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return (double) parsedExpiresAt + (double) parsedCreatedAt + (double) parsedSequence;
    }
}
