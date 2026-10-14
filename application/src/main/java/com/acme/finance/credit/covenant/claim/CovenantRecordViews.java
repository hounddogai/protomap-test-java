package com.acme.finance.credit.covenant.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantRecordViews {
    private CovenantRecordViews() {}

    public static CovenantRecordView toCovenantRecordView(CovenantRecord item) {
        return new CovenantRecordView(
                item.getCode(),
                item.getTitle(),
                item.getCostCenter(),
                item.getChannel(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantRecordView> toCovenantRecordViews(List<CovenantRecord> items) {
        List<CovenantRecordView> views = new ArrayList<>();
        for (CovenantRecord item : items) {
            views.add(toCovenantRecordView(item));
        }
        return views;
    }

    public static double sumCovenantRecordView(CovenantRecordView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
