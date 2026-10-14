package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.text.Text;

/** A fund summary as the fund team keeps it. */
public final class FundSummary {
    private final String code;
    private String name;
    private String channel;
    private double principal;
    private final double budget;
    private final double floorValue;
    private final String currency;
    private final double approvalLimit;
    private final int windowDays;
    private FundSummaryStatus status;

    public FundSummary(
            String code,
            String name,
            String channel,
            double principal,
            double budget,
            double floorValue,
            String currency,
            double approvalLimit,
            int windowDays,
            FundSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.principal = principal;
        this.budget = budget;
        this.floorValue = floorValue;
        this.currency = currency;
        this.approvalLimit = approvalLimit;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getBudget() {
        return budget;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getCurrency() {
        return currency;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public FundSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(FundSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FundSummaryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FundSummaryStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == FundSummaryStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == FundSummaryStatus.SUSPENDED || next == FundSummaryStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == FundSummaryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FundSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveExposure() {
        return Math.round((principal + (double) windowDays) * 100.0) / 100.0;
    }

    public FundSummary copy() {
        return new FundSummary(
                code,
                name,
                channel,
                principal,
                budget,
                floorValue,
                currency,
                approvalLimit,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
