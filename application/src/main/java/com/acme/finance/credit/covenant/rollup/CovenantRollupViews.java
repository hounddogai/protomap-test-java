package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantRollupViews {
    private CovenantRollupViews() {}

    public static CovenantRollupView toCovenantRollupView(CovenantRollup item) {
        return new CovenantRollupView(
                item.getCode(),
                item.getName(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getCurrency(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantRollupView> toCovenantRollupViews(List<CovenantRollup> items) {
        List<CovenantRollupView> views = new ArrayList<>();
        for (CovenantRollup item : items) {
            views.add(toCovenantRollupView(item));
        }
        return views;
    }

    public static double sumCovenantRollupView(CovenantRollupView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedCeiling + parsedInterestRate;
    }
}
