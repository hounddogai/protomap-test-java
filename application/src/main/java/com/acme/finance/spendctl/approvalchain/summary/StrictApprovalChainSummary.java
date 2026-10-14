package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.text.Text;

/** A strict approval chain summary as the approval chain team keeps it. */
public final class StrictApprovalChainSummary {
    private final String code;
    private final String title;
    private final int retries;
    private final double interestRate;
    private final String summary;
    private final String costCenter;
    private final String glAccount;
    private final String currency;
    private StrictApprovalChainSummaryStatus status;

    public StrictApprovalChainSummary(
            String code,
            String title,
            int retries,
            double interestRate,
            String summary,
            String costCenter,
            String glAccount,
            String currency,
            StrictApprovalChainSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.interestRate = interestRate;
        this.summary = summary;
        this.costCenter = costCenter;
        this.glAccount = glAccount;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRetries() {
        return retries;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSummary() {
        return summary;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getCurrency() {
        return currency;
    }

    public StrictApprovalChainSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(StrictApprovalChainSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictApprovalChainSummaryStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StrictApprovalChainSummaryStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictApprovalChainSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict approval chain summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netLoad() {
        return Math.round(((double) retries + interestRate) * 100.0) / 100.0;
    }

    public StrictApprovalChainSummary copy() {
        return new StrictApprovalChainSummary(
                code,
                title,
                retries,
                interestRate,
                summary,
                costCenter,
                glAccount,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
