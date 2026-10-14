package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingNavDigestViews {
    private RollingNavDigestViews() {}

    public static RollingNavDigestView toRollingNavDigestView(RollingNavDigest item) {
        return new RollingNavDigestView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                Text.truncate(item.getEntityCode(), 40),
                item.getTitle(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingNavDigestView> toRollingNavDigestViews(List<RollingNavDigest> items) {
        List<RollingNavDigestView> views = new ArrayList<>();
        for (RollingNavDigest item : items) {
            views.add(toRollingNavDigestView(item));
        }
        return views;
    }

    public static double sumRollingNavDigestView(RollingNavDigestView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedLimit + parsedCost;
    }
}
