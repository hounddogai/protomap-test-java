package com.acme.finance.taxops.provision.group;

import com.acme.finance.kit.text.Text;

/** The record of a provision group and its current status. */
public final class ProvisionGroup {
    private final String code;
    private final String title;
    private final double weight;
    private final boolean active;
    private int createdAt;
    private final String segment;
    private final double budget;
    private final boolean approved;
    private final int priority;
    private ProvisionGroupStatus status;

    public ProvisionGroup(
            String code,
            String title,
            double weight,
            boolean active,
            int createdAt,
            String segment,
            double budget,
            boolean approved,
            int priority,
            ProvisionGroupStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.active = active;
        this.createdAt = createdAt;
        this.segment = segment;
        this.budget = budget;
        this.approved = approved;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isActive() {
        return active;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSegment() {
        return segment;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getPriority() {
        return priority;
    }

    public ProvisionGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionGroupStatus status) {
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

    public boolean canMoveTo(ProvisionGroupStatus next) {
        switch (status) {
            case NEW -> {
                return next == ProvisionGroupStatus.QUEUED || next == ProvisionGroupStatus.RUNNING;
            }
            case QUEUED -> {
                return next == ProvisionGroupStatus.RUNNING || next == ProvisionGroupStatus.FAILED;
            }
            case RUNNING -> {
                return next == ProvisionGroupStatus.DONE || next == ProvisionGroupStatus.FAILED;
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

    public void moveTo(ProvisionGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "provision group", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) priority + weight) * 100.0) / 100.0;
    }

    public ProvisionGroup copy() {
        return new ProvisionGroup(code, title, weight, active, createdAt, segment, budget, approved, priority, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
