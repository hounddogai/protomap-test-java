package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualCollateralAssignmentViews {
    private ManualCollateralAssignmentViews() {}

    public static ManualCollateralAssignmentView toManualCollateralAssignmentView(ManualCollateralAssignment item) {
        return new ManualCollateralAssignmentView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualCollateralAssignmentView> toManualCollateralAssignmentViews(List<ManualCollateralAssignment> items) {
        List<ManualCollateralAssignmentView> views = new ArrayList<>();
        for (ManualCollateralAssignment item : items) {
            views.add(toManualCollateralAssignmentView(item));
        }
        return views;
    }

    public static double sumManualCollateralAssignmentView(ManualCollateralAssignmentView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedApprovalLimit + parsedMinimum;
    }
}
