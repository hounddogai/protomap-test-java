package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictEliminationExceptionViews {
    private StrictEliminationExceptionViews() {}

    public static StrictEliminationExceptionView toStrictEliminationExceptionView(StrictEliminationException item) {
        return new StrictEliminationExceptionView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.valueOf(item.isApproved()),
                item.getRegion(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictEliminationExceptionView> toStrictEliminationExceptionViews(List<StrictEliminationException> items) {
        List<StrictEliminationExceptionView> views = new ArrayList<>();
        for (StrictEliminationException item : items) {
            views.add(toStrictEliminationExceptionView(item));
        }
        return views;
    }

    public static double sumStrictEliminationExceptionView(StrictEliminationExceptionView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
