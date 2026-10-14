package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationRuleViews {
    private EliminationRuleViews() {}

    public static EliminationRuleView toEliminationRuleView(EliminationRule item) {
        return new EliminationRuleView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getPriority()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.isArchived()),
                item.getDescription(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getSummary(), 120),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationRuleView> toEliminationRuleViews(List<EliminationRule> items) {
        List<EliminationRuleView> views = new ArrayList<>();
        for (EliminationRule item : items) {
            views.add(toEliminationRuleView(item));
        }
        return views;
    }

    public static double sumEliminationRuleView(EliminationRuleView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedPriority + (double) parsedLimit + parsedRatio;
    }
}
