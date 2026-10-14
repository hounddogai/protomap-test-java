package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainCheckpointViews {
    private ApprovalChainCheckpointViews() {}

    public static ApprovalChainCheckpointView toApprovalChainCheckpointView(ApprovalChainCheckpoint item) {
        return new ApprovalChainCheckpointView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getSource(), 80),
                Text.truncate(item.getGlAccount(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getQuantity()),
                item.getContactEmail(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainCheckpointView> toApprovalChainCheckpointViews(List<ApprovalChainCheckpoint> items) {
        List<ApprovalChainCheckpointView> views = new ArrayList<>();
        for (ApprovalChainCheckpoint item : items) {
            views.add(toApprovalChainCheckpointView(item));
        }
        return views;
    }

    public static double sumApprovalChainCheckpointView(ApprovalChainCheckpointView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedMinimum + (double) parsedQuantity + (double) parsedPriority;
    }
}
