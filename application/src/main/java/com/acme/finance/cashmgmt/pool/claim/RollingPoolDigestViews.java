package com.acme.finance.cashmgmt.pool.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingPoolDigestViews {
    private RollingPoolDigestViews() {}

    public static RollingPoolDigestView toRollingPoolDigestView(RollingPoolDigest item) {
        return new RollingPoolDigestView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingPoolDigestView> toRollingPoolDigestViews(List<RollingPoolDigest> items) {
        List<RollingPoolDigestView> views = new ArrayList<>();
        for (RollingPoolDigest item : items) {
            views.add(toRollingPoolDigestView(item));
        }
        return views;
    }

    public static double sumRollingPoolDigestView(RollingPoolDigestView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedThreshold + (double) parsedValueDate;
    }
}
