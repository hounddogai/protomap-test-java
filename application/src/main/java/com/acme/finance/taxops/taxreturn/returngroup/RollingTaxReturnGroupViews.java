package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingTaxReturnGroupViews {
    private RollingTaxReturnGroupViews() {}

    public static RollingTaxReturnGroupView toRollingTaxReturnGroupView(RollingTaxReturnGroup item) {
        return new RollingTaxReturnGroupView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getSegment(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getExternalRef(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingTaxReturnGroupView> toRollingTaxReturnGroupViews(List<RollingTaxReturnGroup> items) {
        List<RollingTaxReturnGroupView> views = new ArrayList<>();
        for (RollingTaxReturnGroup item : items) {
            views.add(toRollingTaxReturnGroupView(item));
        }
        return views;
    }

    public static double sumRollingTaxReturnGroupView(RollingTaxReturnGroupView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedCeiling + (double) parsedPriority + (double) parsedBatchSize;
    }
}
