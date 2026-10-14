package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationAssignmentViews {
    private EliminationAssignmentViews() {}

    public static EliminationAssignmentView toEliminationAssignmentView(EliminationAssignment item) {
        return new EliminationAssignmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationAssignmentView> toEliminationAssignmentViews(List<EliminationAssignment> items) {
        List<EliminationAssignmentView> views = new ArrayList<>();
        for (EliminationAssignment item : items) {
            views.add(toEliminationAssignmentView(item));
        }
        return views;
    }

    public static double sumEliminationAssignmentView(EliminationAssignmentView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedMaximum;
    }
}
