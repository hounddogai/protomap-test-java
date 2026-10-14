package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainBatchViews {
    private ApprovalChainBatchViews() {}

    public static ApprovalChainBatchView toApprovalChainBatchView(ApprovalChainBatch item) {
        return new ApprovalChainBatchView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getBatchSize()),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainBatchView> toApprovalChainBatchViews(List<ApprovalChainBatch> items) {
        List<ApprovalChainBatchView> views = new ArrayList<>();
        for (ApprovalChainBatch item : items) {
            views.add(toApprovalChainBatchView(item));
        }
        return views;
    }

    public static double sumApprovalChainBatchView(ApprovalChainBatchView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedBudget + (double) parsedVersion + (double) parsedBatchSize;
    }
}
