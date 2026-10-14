package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.text.Text;

/** One distribution budget, with what the planners need to act on it. */
public final class DistributionBudget {
    private final String code;
    private final String name;
    private final int quantity;
    private final double cost;
    private final String costCenter;
    private final double maximum;
    private final boolean pinned;
    private final String reviewer;
    private final boolean active;
    private final String category;
    private final String title;
    private DistributionBudgetStatus status;

    public DistributionBudget(
            String code,
            String name,
            int quantity,
            double cost,
            String costCenter,
            double maximum,
            boolean pinned,
            String reviewer,
            boolean active,
            String category,
            String title,
            DistributionBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.cost = cost;
        this.costCenter = costCenter;
        this.maximum = maximum;
        this.pinned = pinned;
        this.reviewer = reviewer;
        this.active = active;
        this.category = category;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getCost() {
        return cost;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isActive() {
        return active;
    }

    public String getCategory() {
        return category;
    }

    public String getTitle() {
        return title;
    }

    public DistributionBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionBudgetStatus status) {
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

    public boolean canMoveTo(DistributionBudgetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == DistributionBudgetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(DistributionBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedExposure() {
        return Math.round((cost - (double) quantity) * 100.0) / 100.0;
    }

    public DistributionBudget copy() {
        return new DistributionBudget(
                code,
                name,
                quantity,
                cost,
                costCenter,
                maximum,
                pinned,
                reviewer,
                active,
                category,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
