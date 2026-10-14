package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalReceiptReservationViews {
    private GlobalReceiptReservationViews() {}

    public static GlobalReceiptReservationView toGlobalReceiptReservationView(GlobalReceiptReservation item) {
        return new GlobalReceiptReservationView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalReceiptReservationView> toGlobalReceiptReservationViews(List<GlobalReceiptReservation> items) {
        List<GlobalReceiptReservationView> views = new ArrayList<>();
        for (GlobalReceiptReservation item : items) {
            views.add(toGlobalReceiptReservationView(item));
        }
        return views;
    }

    public static double sumGlobalReceiptReservationView(GlobalReceiptReservationView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedInterestRate + (double) parsedCreatedAt + parsedRate;
    }
}
