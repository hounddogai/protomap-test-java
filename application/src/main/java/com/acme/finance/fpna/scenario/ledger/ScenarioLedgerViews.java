package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioLedgerViews {
    private ScenarioLedgerViews() {}

    public static ScenarioLedgerView toScenarioLedgerView(ScenarioLedger item) {
        return new ScenarioLedgerView(
                item.getCode(),
                item.getTitle(),
                item.getCostCenter(),
                item.getUnit(),
                Text.truncate(item.getLedgerCode(), 40),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioLedgerView> toScenarioLedgerViews(List<ScenarioLedger> items) {
        List<ScenarioLedgerView> views = new ArrayList<>();
        for (ScenarioLedger item : items) {
            views.add(toScenarioLedgerView(item));
        }
        return views;
    }

    public static double sumScenarioLedgerView(ScenarioLedgerView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedBookingDate + parsedMargin + (double) parsedTenorDays;
    }
}
