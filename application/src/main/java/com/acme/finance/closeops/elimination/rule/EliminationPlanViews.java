package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationPlanViews {
    private EliminationPlanViews() {}

    public static EliminationPlanView toEliminationPlanView(EliminationPlan item) {
        return new EliminationPlanView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationPlanView> toEliminationPlanViews(List<EliminationPlan> items) {
        List<EliminationPlanView> views = new ArrayList<>();
        for (EliminationPlan item : items) {
            views.add(toEliminationPlanView(item));
        }
        return views;
    }

    public static double sumEliminationPlanView(EliminationPlanView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedVersion + parsedPrincipal + (double) parsedExpiresAt;
    }
}
