package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.text.Text;

/** A rolling credit line bundle as the credit line team keeps it. */
public final class RollingCreditLineBundle {
    private final String code;
    private final String label;
    private String costCenter;
    private String category;
    private final double budget;
    private RollingCreditLineBundleStatus status;

    public RollingCreditLineBundle(
            String code,
            String label,
            String costCenter,
            String category,
            double budget,
            RollingCreditLineBundleStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.category = category;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getBudget() {
        return budget;
    }

    public RollingCreditLineBundleStatus getStatus() {
        return status;
    }

    public void setStatus(RollingCreditLineBundleStatus status) {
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

    public boolean canMoveTo(RollingCreditLineBundleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RollingCreditLineBundleStatus.CLOSED;
            }
            case PENDING -> {
                return next == RollingCreditLineBundleStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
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

    public void moveTo(RollingCreditLineBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling credit line bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return budget;
    }

    public RollingCreditLineBundle copy() {
        return new RollingCreditLineBundle(code, label, costCenter, category, budget, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
