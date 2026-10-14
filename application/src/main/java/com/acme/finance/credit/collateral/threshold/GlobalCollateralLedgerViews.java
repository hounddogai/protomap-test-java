package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalCollateralLedgerViews {
    private GlobalCollateralLedgerViews() {}

    public static GlobalCollateralLedgerView toGlobalCollateralLedgerView(GlobalCollateralLedger item) {
        return new GlobalCollateralLedgerView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isArchived()),
                item.getLedgerCode(),
                Text.truncate(item.getChannel(), 64),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getCountry(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalCollateralLedgerView> toGlobalCollateralLedgerViews(List<GlobalCollateralLedger> items) {
        List<GlobalCollateralLedgerView> views = new ArrayList<>();
        for (GlobalCollateralLedger item : items) {
            views.add(toGlobalCollateralLedgerView(item));
        }
        return views;
    }

    public static double sumGlobalCollateralLedgerView(GlobalCollateralLedgerView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedStartsAt + (double) parsedLimit + parsedMinimum;
    }
}
