package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedCollateralRollupViews {
    private CappedCollateralRollupViews() {}

    public static CappedCollateralRollupView toCappedCollateralRollupView(CappedCollateralRollup item) {
        return new CappedCollateralRollupView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.valueOf(item.isActive()),
                Text.truncate(item.getCostCenter(), 80),
                item.getLedgerCode(),
                Text.truncate(item.getName(), 120),
                item.getTimezone(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedCollateralRollupView> toCappedCollateralRollupViews(List<CappedCollateralRollup> items) {
        List<CappedCollateralRollupView> views = new ArrayList<>();
        for (CappedCollateralRollup item : items) {
            views.add(toCappedCollateralRollupView(item));
        }
        return views;
    }

    public static double sumCappedCollateralRollupView(CappedCollateralRollupView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return (double) parsedRetries + parsedApprovalLimit;
    }
}
