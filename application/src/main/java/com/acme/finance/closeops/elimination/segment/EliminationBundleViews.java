package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationBundleViews {
    private EliminationBundleViews() {}

    public static EliminationBundleView toEliminationBundleView(EliminationBundle item) {
        return new EliminationBundleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Text.truncate(item.getContactEmail(), 80),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getUnit(),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationBundleView> toEliminationBundleViews(List<EliminationBundle> items) {
        List<EliminationBundleView> views = new ArrayList<>();
        for (EliminationBundle item : items) {
            views.add(toEliminationBundleView(item));
        }
        return views;
    }

    public static double sumEliminationBundleView(EliminationBundleView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedFxRate + parsedExposure + parsedApprovalLimit;
    }
}
