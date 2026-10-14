package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.text.Text;

/** A pending plan version budget. Its code is unique within a tenant. */
public final class PendingPlanVersionBudget {
    private String code;
    private final String title;
    private final String category;
    private int capacity;
    private String label;
    private final String currency;
    private final double maximum;
    private final int windowDays;
    private final String description;
    private double ratio;
    private final String checksum;
    private PendingPlanVersionBudgetStatus status;

    public PendingPlanVersionBudget(
            String code,
            String title,
            String category,
            int capacity,
            String label,
            String currency,
            double maximum,
            int windowDays,
            String description,
            double ratio,
            String checksum,
            PendingPlanVersionBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.capacity = capacity;
        this.label = label;
        this.currency = currency;
        this.maximum = maximum;
        this.windowDays = windowDays;
        this.description = description;
        this.ratio = ratio;
        this.checksum = checksum;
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

    public String getCategory() {
        return category;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCurrency() {
        return currency;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getDescription() {
        return description;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getChecksum() {
        return checksum;
    }

    public PendingPlanVersionBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PendingPlanVersionBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingPlanVersionBudgetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PendingPlanVersionBudgetStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PendingPlanVersionBudgetStatus.DRAINING;
            }
            case DRAINING -> {
                return next == PendingPlanVersionBudgetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingPlanVersionBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending plan version budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "pending plan version budget", code);
    }

    public double weightedValue() {
        return Math.round((double) windowDays * ratio * 100.0) / 100.0;
    }

    public PendingPlanVersionBudget copy() {
        return new PendingPlanVersionBudget(
                code,
                title,
                category,
                capacity,
                label,
                currency,
                maximum,
                windowDays,
                description,
                ratio,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
