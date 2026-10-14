package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyCovenantRecordViews {
    private LegacyCovenantRecordViews() {}

    public static LegacyCovenantRecordView toLegacyCovenantRecordView(LegacyCovenantRecord item) {
        return new LegacyCovenantRecordView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyCovenantRecordView> toLegacyCovenantRecordViews(List<LegacyCovenantRecord> items) {
        List<LegacyCovenantRecordView> views = new ArrayList<>();
        for (LegacyCovenantRecord item : items) {
            views.add(toLegacyCovenantRecordView(item));
        }
        return views;
    }

    public static double sumLegacyCovenantRecordView(LegacyCovenantRecordView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedScore = Double.parseDouble(view.score());
        return parsedBudget + parsedScore;
    }
}
