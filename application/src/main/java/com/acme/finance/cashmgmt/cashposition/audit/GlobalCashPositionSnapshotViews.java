package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalCashPositionSnapshotViews {
    private GlobalCashPositionSnapshotViews() {}

    public static GlobalCashPositionSnapshotView toGlobalCashPositionSnapshotView(GlobalCashPositionSnapshot item) {
        return new GlobalCashPositionSnapshotView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCounterparty(), 40),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalCashPositionSnapshotView> toGlobalCashPositionSnapshotViews(List<GlobalCashPositionSnapshot> items) {
        List<GlobalCashPositionSnapshotView> views = new ArrayList<>();
        for (GlobalCashPositionSnapshot item : items) {
            views.add(toGlobalCashPositionSnapshotView(item));
        }
        return views;
    }

    public static double sumGlobalCashPositionSnapshotView(GlobalCashPositionSnapshotView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
