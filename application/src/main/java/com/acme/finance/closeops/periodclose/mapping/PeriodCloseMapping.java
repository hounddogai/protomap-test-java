package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a period close mapping and its current status. */
public final class PeriodCloseMapping {
    private final String code;
    private String name;
    private double budget;
    private double margin;
    private final double score;
    private final int bookingDate;
    private final int priority;
    private final double weight;
    private final double approvalLimit;
    private PeriodCloseMappingStatus status;

    public PeriodCloseMapping(
            String code,
            String name,
            double budget,
            double margin,
            double score,
            int bookingDate,
            int priority,
            double weight,
            double approvalLimit,
            PeriodCloseMappingStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.margin = margin;
        this.score = score;
        this.bookingDate = bookingDate;
        this.priority = priority;
        this.weight = weight;
        this.approvalLimit = approvalLimit;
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

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getScore() {
        return score;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getPriority() {
        return priority;
    }

    public double getWeight() {
        return weight;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public PeriodCloseMappingStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseMappingStatus status) {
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

    public boolean canMoveTo(PeriodCloseMappingStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == PeriodCloseMappingStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PeriodCloseMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round((double) priority * score * 100.0) / 100.0;
    }

    public PeriodCloseMapping copy() {
        return new PeriodCloseMapping(
                code,
                name,
                budget,
                margin,
                score,
                bookingDate,
                priority,
                weight,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
