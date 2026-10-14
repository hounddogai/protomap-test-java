package com.acme.finance.closeops.elimination.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationGroupViews {
    private EliminationGroupViews() {}

    public static EliminationGroupView toEliminationGroupView(EliminationGroup item) {
        return new EliminationGroupView(
                item.getCode(),
                item.getLabel(),
                item.getTitle(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getTimezone(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationGroupView> toEliminationGroupViews(List<EliminationGroup> items) {
        List<EliminationGroupView> views = new ArrayList<>();
        for (EliminationGroup item : items) {
            views.add(toEliminationGroupView(item));
        }
        return views;
    }

    public static double sumEliminationGroupView(EliminationGroupView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedFloorValue + parsedApprovalLimit + (double) parsedPriority;
    }
}
