package com.acme.finance.credit.collateral.collateralestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralAuditViews {
    private CollateralAuditViews() {}

    public static CollateralAuditView toCollateralAuditView(CollateralAudit item) {
        return new CollateralAuditView(
                item.getCode(),
                item.getTitle(),
                item.getCategory(),
                Text.truncate(item.getDescription(), 40),
                Text.truncate(item.getOwnerId(), 120),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CollateralAuditView> toCollateralAuditViews(List<CollateralAudit> items) {
        List<CollateralAuditView> views = new ArrayList<>();
        for (CollateralAudit item : items) {
            views.add(toCollateralAuditView(item));
        }
        return views;
    }

    public static double sumCollateralAuditView(CollateralAuditView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
