package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.text.Text;

/** A approval chain rule. Its code is unique within a tenant. */
public final class ApprovalChainRule {
    private String code;
    private final String title;
    private final double cost;
    private final int tenorDays;
    private double ceiling;
    private int version;
    private final double approvalLimit;
    private final boolean visible;
    private final int bookingDate;
    private final double discount;
    private ApprovalChainRuleStatus status;

    public ApprovalChainRule(
            String code,
            String title,
            double cost,
            int tenorDays,
            double ceiling,
            int version,
            double approvalLimit,
            boolean visible,
            int bookingDate,
            double discount,
            ApprovalChainRuleStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.tenorDays = tenorDays;
        this.ceiling = ceiling;
        this.version = version;
        this.approvalLimit = approvalLimit;
        this.visible = visible;
        this.bookingDate = bookingDate;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getCost() {
        return cost;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getDiscount() {
        return discount;
    }

    public ApprovalChainRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainRuleStatus status) {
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

    public boolean canMoveTo(ApprovalChainRuleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ApprovalChainRuleStatus.ACTIVE || next == ApprovalChainRuleStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == ApprovalChainRuleStatus.SUSPENDED || next == ApprovalChainRuleStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netLoad() {
        return Math.round((discount + (double) bookingDate) * 100.0) / 100.0;
    }

    public ApprovalChainRule copy() {
        return new ApprovalChainRule(
                code,
                title,
                cost,
                tenorDays,
                ceiling,
                version,
                approvalLimit,
                visible,
                bookingDate,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
