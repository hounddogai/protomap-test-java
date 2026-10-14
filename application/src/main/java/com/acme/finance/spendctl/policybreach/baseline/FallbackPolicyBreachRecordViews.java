package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPolicyBreachRecordViews {
    private FallbackPolicyBreachRecordViews() {}

    public static FallbackPolicyBreachRecordView toFallbackPolicyBreachRecordView(FallbackPolicyBreachRecord item) {
        return new FallbackPolicyBreachRecordView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getSequence()),
                item.getLedgerCode(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getDurationMinutes()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPolicyBreachRecordView> toFallbackPolicyBreachRecordViews(List<FallbackPolicyBreachRecord> items) {
        List<FallbackPolicyBreachRecordView> views = new ArrayList<>();
        for (FallbackPolicyBreachRecord item : items) {
            views.add(toFallbackPolicyBreachRecordView(item));
        }
        return views;
    }

    public static double sumFallbackPolicyBreachRecordView(FallbackPolicyBreachRecordView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedVersion + (double) parsedSequence + (double) parsedQuantity;
    }
}
