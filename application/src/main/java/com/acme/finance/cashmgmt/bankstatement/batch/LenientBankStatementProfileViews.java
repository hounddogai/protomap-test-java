package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientBankStatementProfileViews {
    private LenientBankStatementProfileViews() {}

    public static LenientBankStatementProfileView toLenientBankStatementProfileView(LenientBankStatementProfile item) {
        return new LenientBankStatementProfileView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getOwnerId(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getGlAccount(), 40),
                Text.truncate(item.getCurrency(), 120),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientBankStatementProfileView> toLenientBankStatementProfileViews(List<LenientBankStatementProfile> items) {
        List<LenientBankStatementProfileView> views = new ArrayList<>();
        for (LenientBankStatementProfile item : items) {
            views.add(toLenientBankStatementProfileView(item));
        }
        return views;
    }

    public static double sumLenientBankStatementProfileView(LenientBankStatementProfileView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedRatio + (double) parsedCapacity + parsedCost;
    }
}
