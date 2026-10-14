package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyTaxReturnRecordViews {
    private LegacyTaxReturnRecordViews() {}

    public static LegacyTaxReturnRecordView toLegacyTaxReturnRecordView(LegacyTaxReturnRecord item) {
        return new LegacyTaxReturnRecordView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getCreatedAt()),
                item.getCounterparty(),
                Integer.toString(item.getAttempts()),
                item.getRegion(),
                Text.truncate(item.getUnit(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyTaxReturnRecordView> toLegacyTaxReturnRecordViews(List<LegacyTaxReturnRecord> items) {
        List<LegacyTaxReturnRecordView> views = new ArrayList<>();
        for (LegacyTaxReturnRecord item : items) {
            views.add(toLegacyTaxReturnRecordView(item));
        }
        return views;
    }

    public static double sumLegacyTaxReturnRecordView(LegacyTaxReturnRecordView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedCreatedAt + (double) parsedAttempts;
    }
}
