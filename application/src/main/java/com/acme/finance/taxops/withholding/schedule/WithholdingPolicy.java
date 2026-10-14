package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.text.Text;

/** A withholding policy. Its code is unique within a tenant. */
public final class WithholdingPolicy {
    private final String code;
    private final String label;
    private double cost;
    private String ownerId;
    private final String reviewer;
    private final double margin;
    private int quantity;
    private final String unit;
    private WithholdingPolicyStatus status;

    public WithholdingPolicy(
            String code,
            String label,
            double cost,
            String ownerId,
            String reviewer,
            double margin,
            int quantity,
            String unit,
            WithholdingPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.ownerId = ownerId;
        this.reviewer = reviewer;
        this.margin = margin;
        this.quantity = quantity;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMargin() {
        return margin;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getUnit() {
        return unit;
    }

    public WithholdingPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingPolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WithholdingPolicyStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == WithholdingPolicyStatus.DONE || next == WithholdingPolicyStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netTotal() {
        return Math.round((margin + (double) quantity) * 100.0) / 100.0;
    }

    public WithholdingPolicy copy() {
        return new WithholdingPolicy(code, label, cost, ownerId, reviewer, margin, quantity, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
