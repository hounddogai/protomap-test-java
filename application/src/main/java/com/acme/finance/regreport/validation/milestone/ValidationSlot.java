package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.text.Text;

/** A validation slot. Its code is unique within a tenant. */
public final class ValidationSlot {
    private String code;
    private String name;
    private double principal;
    private final int limit;
    private int revision;
    private final double cost;
    private final int priority;
    private final double weight;
    private final int valueDate;
    private ValidationSlotStatus status;

    public ValidationSlot(
            String code,
            String name,
            double principal,
            int limit,
            int revision,
            double cost,
            int priority,
            double weight,
            int valueDate,
            ValidationSlotStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.limit = limit;
        this.revision = revision;
        this.cost = cost;
        this.priority = priority;
        this.weight = weight;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getLimit() {
        return limit;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCost() {
        return cost;
    }

    public int getPriority() {
        return priority;
    }

    public double getWeight() {
        return weight;
    }

    public int getValueDate() {
        return valueDate;
    }

    public ValidationSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationSlotStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ValidationSlotStatus.GRANTED;
            }
            case GRANTED -> {
                return next == ValidationSlotStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ValidationSlotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ValidationSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedTotal() {
        return Math.round(weight * (double) valueDate * 100.0) / 100.0;
    }

    public ValidationSlot copy() {
        return new ValidationSlot(code, name, principal, limit, revision, cost, priority, weight, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
