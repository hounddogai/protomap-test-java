package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingFundSnapshotViews {
    private RollingFundSnapshotViews() {}

    public static RollingFundSnapshotView toRollingFundSnapshotView(RollingFundSnapshot item) {
        return new RollingFundSnapshotView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getCategory(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingFundSnapshotView> toRollingFundSnapshotViews(List<RollingFundSnapshot> items) {
        List<RollingFundSnapshotView> views = new ArrayList<>();
        for (RollingFundSnapshot item : items) {
            views.add(toRollingFundSnapshotView(item));
        }
        return views;
    }

    public static double sumRollingFundSnapshotView(RollingFundSnapshotView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedMargin;
    }
}
