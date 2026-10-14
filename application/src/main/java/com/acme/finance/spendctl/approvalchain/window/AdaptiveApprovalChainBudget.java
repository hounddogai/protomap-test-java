package com.acme.finance.spendctl.approvalchain.window;

import com.acme.finance.kit.text.Text;

/** One adaptive approval chain budget, with what the planners need to act on it. */
public final class AdaptiveApprovalChainBudget {
    private final String code;
    private final String title;
    private final int windowDays;
    private final int retries;
    private final String externalRef;
    private final double taxRate;
    private final String category;
    private final double interestRate;
    private AdaptiveApprovalChainBudgetStatus status;

    public AdaptiveApprovalChainBudget(
            String code,
            String title,
            int windowDays,
            int retries,
            String externalRef,
            double taxRate,
            String category,
            double interestRate,
            AdaptiveApprovalChainBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.windowDays = windowDays;
        this.retries = retries;
        this.externalRef = externalRef;
        this.taxRate = taxRate;
        this.category = category;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getRetries() {
        return retries;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCategory() {
        return category;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public AdaptiveApprovalChainBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveApprovalChainBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveApprovalChainBudgetStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AdaptiveApprovalChainBudgetStatus.RESOLVED || next == AdaptiveApprovalChainBudgetStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveApprovalChainBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive approval chain budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedVolume() {
        return Math.round(((double) windowDays + (double) retries) * 100.0) / 100.0;
    }

    public AdaptiveApprovalChainBudget copy() {
        return new AdaptiveApprovalChainBudget(
                code,
                title,
                windowDays,
                retries,
                externalRef,
                taxRate,
                category,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
