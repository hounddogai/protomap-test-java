package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BankStatementReservationViews {
    private BankStatementReservationViews() {}

    public static BankStatementReservationView toBankStatementReservationView(BankStatementReservation item) {
        return new BankStatementReservationView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getCountry(), 64),
                item.getLocale(),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BankStatementReservationView> toBankStatementReservationViews(List<BankStatementReservation> items) {
        List<BankStatementReservationView> views = new ArrayList<>();
        for (BankStatementReservation item : items) {
            views.add(toBankStatementReservationView(item));
        }
        return views;
    }

    public static double sumBankStatementReservationView(BankStatementReservationView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedCreatedAt + parsedThreshold + (double) parsedAttempts;
    }
}
