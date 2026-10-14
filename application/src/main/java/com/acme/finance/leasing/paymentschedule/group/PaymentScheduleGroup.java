package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.text.Text;

/** The record of a payment schedule group and its current status. */
public final class PaymentScheduleGroup {
    private String code;
    private String label;
    private final double budget;
    private String reviewer;
    private final String title;
    private PaymentScheduleGroupStatus status;

    public PaymentScheduleGroup(
            String code,
            String label,
            double budget,
            String reviewer,
            String title,
            PaymentScheduleGroupStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.reviewer = reviewer;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getBudget() {
        return budget;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getTitle() {
        return title;
    }

    public PaymentScheduleGroupStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleGroupStatus status) {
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

    public boolean canMoveTo(PaymentScheduleGroupStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == PaymentScheduleGroupStatus.REOPENED || next == PaymentScheduleGroupStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == PaymentScheduleGroupStatus.REOPENED;
            }
            case REOPENED -> {
                return next == PaymentScheduleGroupStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return budget;
    }

    public PaymentScheduleGroup copy() {
        return new PaymentScheduleGroup(code, label, budget, reviewer, title, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
