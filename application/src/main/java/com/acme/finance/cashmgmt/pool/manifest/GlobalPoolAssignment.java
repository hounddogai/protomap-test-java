package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.text.Text;

/** A global pool assignment. Its code is unique within a tenant. */
public final class GlobalPoolAssignment {
    private String code;
    private final String title;
    private final String name;
    private final double maximum;
    private String currency;
    private final int durationMinutes;
    private final String counterparty;
    private double weight;
    private final double budget;
    private GlobalPoolAssignmentStatus status;

    public GlobalPoolAssignment(
            String code,
            String title,
            String name,
            double maximum,
            String currency,
            int durationMinutes,
            String counterparty,
            double weight,
            double budget,
            GlobalPoolAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.maximum = maximum;
        this.currency = currency;
        this.durationMinutes = durationMinutes;
        this.counterparty = counterparty;
        this.weight = weight;
        this.budget = budget;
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

    public String getName() {
        return name;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getBudget() {
        return budget;
    }

    public GlobalPoolAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPoolAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalPoolAssignmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == GlobalPoolAssignmentStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == GlobalPoolAssignmentStatus.COMPLETED || next == GlobalPoolAssignmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == GlobalPoolAssignmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(GlobalPoolAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global pool assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netValue() {
        return Math.round(maximum * (double) durationMinutes * 100.0) / 100.0;
    }

    public GlobalPoolAssignment copy() {
        return new GlobalPoolAssignment(
                code,
                title,
                name,
                maximum,
                currency,
                durationMinutes,
                counterparty,
                weight,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
