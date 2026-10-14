package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainPlanViews {
    private ApprovalChainPlanViews() {}

    public static ApprovalChainPlanView toApprovalChainPlanView(ApprovalChainPlan item) {
        return new ApprovalChainPlanView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getGlAccount(), 40),
                Text.truncate(item.getReviewer(), 120),
                Integer.toString(item.getAttempts()),
                item.getUnit(),
                Text.truncate(item.getEntityCode(), 120),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainPlanView> toApprovalChainPlanViews(List<ApprovalChainPlan> items) {
        List<ApprovalChainPlanView> views = new ArrayList<>();
        for (ApprovalChainPlan item : items) {
            views.add(toApprovalChainPlanView(item));
        }
        return views;
    }

    public static double sumApprovalChainPlanView(ApprovalChainPlanView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedSequence + (double) parsedAttempts + (double) parsedRetries;
    }
}
