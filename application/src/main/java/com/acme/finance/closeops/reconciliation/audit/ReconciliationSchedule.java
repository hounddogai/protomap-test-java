package com.acme.finance.closeops.reconciliation.audit;

import com.acme.finance.kit.text.Text;

/** One reconciliation schedule, with what the planners need to act on it. */
public final class ReconciliationSchedule {
    private final String code;
    private final String title;
    private final double budget;
    private final boolean archived;
    private final double discount;
    private final double rate;
    private final int graceDays;
    private final String name;
    private final double ceiling;
    private ReconciliationScheduleStatus status;

    public ReconciliationSchedule(
            String code,
            String title,
            double budget,
            boolean archived,
            double discount,
            double rate,
            int graceDays,
            String name,
            double ceiling,
            ReconciliationScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.archived = archived;
        this.discount = discount;
        this.rate = rate;
        this.graceDays = graceDays;
        this.name = name;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getDiscount() {
        return discount;
    }

    public double getRate() {
        return rate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public ReconciliationScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationScheduleStatus status) {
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

    public boolean canMoveTo(ReconciliationScheduleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ReconciliationScheduleStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == ReconciliationScheduleStatus.REOPENED || next == ReconciliationScheduleStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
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

    public void moveTo(ReconciliationScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedTotal() {
        return Math.round(rate * (double) graceDays * 100.0) / 100.0;
    }

    public ReconciliationSchedule copy() {
        return new ReconciliationSchedule(
                code,
                title,
                budget,
                archived,
                discount,
                rate,
                graceDays,
                name,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
