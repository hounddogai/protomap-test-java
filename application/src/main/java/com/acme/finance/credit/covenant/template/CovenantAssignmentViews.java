package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantAssignmentViews {
    private CovenantAssignmentViews() {}

    public static CovenantAssignmentView toCovenantAssignmentView(CovenantAssignment item) {
        return new CovenantAssignmentView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getSummary(), 40),
                item.getLedgerCode(),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantAssignmentView> toCovenantAssignmentViews(List<CovenantAssignment> items) {
        List<CovenantAssignmentView> views = new ArrayList<>();
        for (CovenantAssignment item : items) {
            views.add(toCovenantAssignmentView(item));
        }
        return views;
    }

    public static double sumCovenantAssignmentView(CovenantAssignmentView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedRatio;
    }
}
