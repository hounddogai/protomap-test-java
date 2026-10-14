package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionCheckpointViews {
    private CashPositionCheckpointViews() {}

    public static CashPositionCheckpointView toCashPositionCheckpointView(CashPositionCheckpoint item) {
        return new CashPositionCheckpointView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 80),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionCheckpointView> toCashPositionCheckpointViews(List<CashPositionCheckpoint> items) {
        List<CashPositionCheckpointView> views = new ArrayList<>();
        for (CashPositionCheckpoint item : items) {
            views.add(toCashPositionCheckpointView(item));
        }
        return views;
    }

    public static double sumCashPositionCheckpointView(CashPositionCheckpointView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedScore + parsedTaxRate + parsedInterestRate;
    }
}
