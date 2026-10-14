package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantAdjustmentViews {
    private CovenantAdjustmentViews() {}

    public static CovenantAdjustmentView toCovenantAdjustmentView(CovenantAdjustment item) {
        return new CovenantAdjustmentView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.isApproved()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantAdjustmentView> toCovenantAdjustmentViews(List<CovenantAdjustment> items) {
        List<CovenantAdjustmentView> views = new ArrayList<>();
        for (CovenantAdjustment item : items) {
            views.add(toCovenantAdjustmentView(item));
        }
        return views;
    }

    public static double sumCovenantAdjustmentView(CovenantAdjustmentView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedPrincipal + (double) parsedTenorDays + parsedMaximum;
    }
}
