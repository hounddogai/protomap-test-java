package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseGroupViews {
    private PeriodCloseGroupViews() {}

    public static PeriodCloseGroupView toPeriodCloseGroupView(PeriodCloseGroup item) {
        return new PeriodCloseGroupView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getLedgerCode(), 80),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseGroupView> toPeriodCloseGroupViews(List<PeriodCloseGroup> items) {
        List<PeriodCloseGroupView> views = new ArrayList<>();
        for (PeriodCloseGroup item : items) {
            views.add(toPeriodCloseGroupView(item));
        }
        return views;
    }

    public static double sumPeriodCloseGroupView(PeriodCloseGroupView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedCreatedAt + parsedCost;
    }
}
