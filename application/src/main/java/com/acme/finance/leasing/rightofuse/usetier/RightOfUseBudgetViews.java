package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseBudgetViews {
    private RightOfUseBudgetViews() {}

    public static RightOfUseBudgetView toRightOfUseBudgetView(RightOfUseBudget item) {
        return new RightOfUseBudgetView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseBudgetView> toRightOfUseBudgetViews(List<RightOfUseBudget> items) {
        List<RightOfUseBudgetView> views = new ArrayList<>();
        for (RightOfUseBudget item : items) {
            views.add(toRightOfUseBudgetView(item));
        }
        return views;
    }

    public static double sumRightOfUseBudgetView(RightOfUseBudgetView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedDurationMinutes;
    }
}
