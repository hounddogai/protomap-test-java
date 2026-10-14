package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalBankStatementReservationViews {
    private SeasonalBankStatementReservationViews() {}

    public static SeasonalBankStatementReservationView toSeasonalBankStatementReservationView(SeasonalBankStatementReservation item) {
        return new SeasonalBankStatementReservationView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getExternalRef(), 64),
                item.getSource(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalBankStatementReservationView> toSeasonalBankStatementReservationViews(List<SeasonalBankStatementReservation> items) {
        List<SeasonalBankStatementReservationView> views = new ArrayList<>();
        for (SeasonalBankStatementReservation item : items) {
            views.add(toSeasonalBankStatementReservationView(item));
        }
        return views;
    }

    public static double sumSeasonalBankStatementReservationView(SeasonalBankStatementReservationView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedApprovalLimit + (double) parsedCreatedAt + parsedFloorValue;
    }
}
