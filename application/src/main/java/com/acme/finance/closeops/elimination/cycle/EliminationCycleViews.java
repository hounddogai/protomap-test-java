package com.acme.finance.closeops.elimination.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationCycleViews {
    private EliminationCycleViews() {}

    public static EliminationCycleView toEliminationCycleView(EliminationCycle item) {
        return new EliminationCycleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Text.truncate(item.getSource(), 40),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationCycleView> toEliminationCycleViews(List<EliminationCycle> items) {
        List<EliminationCycleView> views = new ArrayList<>();
        for (EliminationCycle item : items) {
            views.add(toEliminationCycleView(item));
        }
        return views;
    }

    public static double sumEliminationCycleView(EliminationCycleView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedExposure;
    }
}
