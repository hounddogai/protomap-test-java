package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingCreditLineBatchViews {
    private RollingCreditLineBatchViews() {}

    public static RollingCreditLineBatchView toRollingCreditLineBatchView(RollingCreditLineBatch item) {
        return new RollingCreditLineBatchView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getSegment(),
                Text.truncate(item.getName(), 80),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingCreditLineBatchView> toRollingCreditLineBatchViews(List<RollingCreditLineBatch> items) {
        List<RollingCreditLineBatchView> views = new ArrayList<>();
        for (RollingCreditLineBatch item : items) {
            views.add(toRollingCreditLineBatchView(item));
        }
        return views;
    }

    public static double sumRollingCreditLineBatchView(RollingCreditLineBatchView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedScore + parsedPrincipal;
    }
}
