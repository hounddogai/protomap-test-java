package com.acme.finance.closeops.elimination.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationLedgerViews {
    private EliminationLedgerViews() {}

    public static EliminationLedgerView toEliminationLedgerView(EliminationLedger item) {
        return new EliminationLedgerView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getLabel(),
                item.getPhone(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getGlAccount(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationLedgerView> toEliminationLedgerViews(List<EliminationLedger> items) {
        List<EliminationLedgerView> views = new ArrayList<>();
        for (EliminationLedger item : items) {
            views.add(toEliminationLedgerView(item));
        }
        return views;
    }

    public static double sumEliminationLedgerView(EliminationLedgerView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedScore + parsedThreshold + parsedMinimum;
    }
}
