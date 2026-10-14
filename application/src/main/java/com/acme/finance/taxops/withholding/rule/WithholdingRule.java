package com.acme.finance.taxops.withholding.rule;

import com.acme.finance.kit.text.Text;

/** The record of a withholding rule and its current status. */
public final class WithholdingRule {
    private final String code;
    private final String title;
    private final int bookingDate;
    private final double interestRate;
    private final String unit;
    private final double weight;
    private final boolean active;
    private final double approvalLimit;
    private final boolean pinned;
    private final String fiscalPeriod;
    private final int attempts;
    private WithholdingRuleStatus status;

    public WithholdingRule(
            String code,
            String title,
            int bookingDate,
            double interestRate,
            String unit,
            double weight,
            boolean active,
            double approvalLimit,
            boolean pinned,
            String fiscalPeriod,
            int attempts,
            WithholdingRuleStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.interestRate = interestRate;
        this.unit = unit;
        this.weight = weight;
        this.active = active;
        this.approvalLimit = approvalLimit;
        this.pinned = pinned;
        this.fiscalPeriod = fiscalPeriod;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getUnit() {
        return unit;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isActive() {
        return active;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getAttempts() {
        return attempts;
    }

    public WithholdingRuleStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WithholdingRuleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == WithholdingRuleStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "withholding rule", code);
    }

    public double netVolume() {
        return Math.round((approvalLimit + (double) attempts) * 100.0) / 100.0;
    }

    public WithholdingRule copy() {
        return new WithholdingRule(
                code,
                title,
                bookingDate,
                interestRate,
                unit,
                weight,
                active,
                approvalLimit,
                pinned,
                fiscalPeriod,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
