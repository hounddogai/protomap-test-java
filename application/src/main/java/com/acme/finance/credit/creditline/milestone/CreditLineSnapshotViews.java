package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineSnapshotViews {
    private CreditLineSnapshotViews() {}

    public static CreditLineSnapshotView toCreditLineSnapshotView(CreditLineSnapshot item) {
        return new CreditLineSnapshotView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineSnapshotView> toCreditLineSnapshotViews(List<CreditLineSnapshot> items) {
        List<CreditLineSnapshotView> views = new ArrayList<>();
        for (CreditLineSnapshot item : items) {
            views.add(toCreditLineSnapshotView(item));
        }
        return views;
    }

    public static double sumCreditLineSnapshotView(CreditLineSnapshotView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedScore + (double) parsedWindowDays + parsedWeight;
    }
}
