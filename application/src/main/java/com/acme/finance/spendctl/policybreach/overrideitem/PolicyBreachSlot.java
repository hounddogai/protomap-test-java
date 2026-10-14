package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.text.Text;

/** A policy breach slot. Its code is unique within a tenant. */
public final class PolicyBreachSlot {
    private final String code;
    private final String name;
    private final int capacity;
    private final String costCenter;
    private final int priority;
    private final String title;
    private final String description;
    private PolicyBreachSlotStatus status;

    public PolicyBreachSlot(
            String code,
            String name,
            int capacity,
            String costCenter,
            int priority,
            String title,
            String description,
            PolicyBreachSlotStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.costCenter = costCenter;
        this.priority = priority;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getPriority() {
        return priority;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public PolicyBreachSlotStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachSlotStatus status) {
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

    public boolean canMoveTo(PolicyBreachSlotStatus next) {
        switch (status) {
            case NEW -> {
                return next == PolicyBreachSlotStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PolicyBreachSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "policy breach slot", code);
    }

    public double netValue() {
        return Math.round(((double) priority + (double) capacity) * 100.0) / 100.0;
    }

    public PolicyBreachSlot copy() {
        return new PolicyBreachSlot(code, name, capacity, costCenter, priority, title, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
