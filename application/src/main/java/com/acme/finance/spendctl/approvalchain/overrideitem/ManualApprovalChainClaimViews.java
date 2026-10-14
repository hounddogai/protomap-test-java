package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualApprovalChainClaimViews {
    private ManualApprovalChainClaimViews() {}

    public static ManualApprovalChainClaimView toManualApprovalChainClaimView(ManualApprovalChainClaim item) {
        return new ManualApprovalChainClaimView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getLocale(),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getDescription(), 64),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualApprovalChainClaimView> toManualApprovalChainClaimViews(List<ManualApprovalChainClaim> items) {
        List<ManualApprovalChainClaimView> views = new ArrayList<>();
        for (ManualApprovalChainClaim item : items) {
            views.add(toManualApprovalChainClaimView(item));
        }
        return views;
    }

    public static double sumManualApprovalChainClaimView(ManualApprovalChainClaimView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedStartsAt + (double) parsedVersion + parsedCeiling;
    }
}
