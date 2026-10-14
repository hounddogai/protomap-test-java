package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseRequestViews {
    private RightOfUseRequestViews() {}

    public static RightOfUseRequestView toRightOfUseRequestView(RightOfUseRequest item) {
        return new RightOfUseRequestView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseRequestView> toRightOfUseRequestViews(List<RightOfUseRequest> items) {
        List<RightOfUseRequestView> views = new ArrayList<>();
        for (RightOfUseRequest item : items) {
            views.add(toRightOfUseRequestView(item));
        }
        return views;
    }

    public static double sumRightOfUseRequestView(RightOfUseRequestView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return parsedTaxRate + parsedFloorValue + parsedApprovalLimit;
    }
}
