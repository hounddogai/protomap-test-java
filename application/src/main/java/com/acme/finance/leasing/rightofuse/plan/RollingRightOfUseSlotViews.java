package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingRightOfUseSlotViews {
    private RollingRightOfUseSlotViews() {}

    public static RollingRightOfUseSlotView toRollingRightOfUseSlotView(RollingRightOfUseSlot item) {
        return new RollingRightOfUseSlotView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getInvoiceRef(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingRightOfUseSlotView> toRollingRightOfUseSlotViews(List<RollingRightOfUseSlot> items) {
        List<RollingRightOfUseSlotView> views = new ArrayList<>();
        for (RollingRightOfUseSlot item : items) {
            views.add(toRollingRightOfUseSlotView(item));
        }
        return views;
    }

    public static double sumRollingRightOfUseSlotView(RollingRightOfUseSlotView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedApprovalLimit + parsedThreshold + parsedRatio;
    }
}
