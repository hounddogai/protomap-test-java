package com.acme.finance.cashmgmt.bankstatement.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingBankStatementReservationViews {
    private RollingBankStatementReservationViews() {}

    public static RollingBankStatementReservationView toRollingBankStatementReservationView(RollingBankStatementReservation item) {
        return new RollingBankStatementReservationView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Text.truncate(item.getSummary(), 64),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingBankStatementReservationView> toRollingBankStatementReservationViews(List<RollingBankStatementReservation> items) {
        List<RollingBankStatementReservationView> views = new ArrayList<>();
        for (RollingBankStatementReservation item : items) {
            views.add(toRollingBankStatementReservationView(item));
        }
        return views;
    }

    public static double sumRollingBankStatementReservationView(RollingBankStatementReservationView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedPrincipal;
    }
}
