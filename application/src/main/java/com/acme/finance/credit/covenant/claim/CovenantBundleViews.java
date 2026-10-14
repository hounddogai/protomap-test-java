package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantBundleViews {
    private CovenantBundleViews() {}

    public static CovenantBundleView toCovenantBundleView(CovenantBundle item) {
        return new CovenantBundleView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getSummary(),
                Text.truncate(item.getPhone(), 40),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantBundleView> toCovenantBundleViews(List<CovenantBundle> items) {
        List<CovenantBundleView> views = new ArrayList<>();
        for (CovenantBundle item : items) {
            views.add(toCovenantBundleView(item));
        }
        return views;
    }

    public static double sumCovenantBundleView(CovenantBundleView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
