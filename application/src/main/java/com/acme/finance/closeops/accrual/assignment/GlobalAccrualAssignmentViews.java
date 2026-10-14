package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalAccrualAssignmentViews {
    private GlobalAccrualAssignmentViews() {}

    public static GlobalAccrualAssignmentView toGlobalAccrualAssignmentView(GlobalAccrualAssignment item) {
        return new GlobalAccrualAssignmentView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getCounterparty(),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getSource(),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalAccrualAssignmentView> toGlobalAccrualAssignmentViews(List<GlobalAccrualAssignment> items) {
        List<GlobalAccrualAssignmentView> views = new ArrayList<>();
        for (GlobalAccrualAssignment item : items) {
            views.add(toGlobalAccrualAssignmentView(item));
        }
        return views;
    }

    public static double sumGlobalAccrualAssignmentView(GlobalAccrualAssignmentView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedCost = Double.parseDouble(view.costText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedRate + parsedCost + parsedPrincipal;
    }
}
