package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingFilingVarianceViews {
    private RollingFilingVarianceViews() {}

    public static RollingFilingVarianceView toRollingFilingVarianceView(RollingFilingVariance item) {
        return new RollingFilingVarianceView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getStartsAt()),
                item.getDescription(),
                item.getCostCenter(),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingFilingVarianceView> toRollingFilingVarianceViews(List<RollingFilingVariance> items) {
        List<RollingFilingVarianceView> views = new ArrayList<>();
        for (RollingFilingVariance item : items) {
            views.add(toRollingFilingVarianceView(item));
        }
        return views;
    }

    public static double sumRollingFilingVarianceView(RollingFilingVarianceView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedBudget + (double) parsedStartsAt;
    }
}
