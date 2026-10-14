package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.text.Text;

/** A strict capital call override. Its code is unique within a tenant. */
public final class StrictCapitalCallOverride {
    private final String code;
    private final String label;
    private final String checksum;
    private final int priority;
    private final double budget;
    private final boolean active;
    private final String segment;
    private final boolean pinned;
    private int endsAt;
    private final double principal;
    private StrictCapitalCallOverrideStatus status;

    public StrictCapitalCallOverride(
            String code,
            String label,
            String checksum,
            int priority,
            double budget,
            boolean active,
            String segment,
            boolean pinned,
            int endsAt,
            double principal,
            StrictCapitalCallOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.priority = priority;
        this.budget = budget;
        this.active = active;
        this.segment = segment;
        this.pinned = pinned;
        this.endsAt = endsAt;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getPriority() {
        return priority;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isActive() {
        return active;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public StrictCapitalCallOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(StrictCapitalCallOverrideStatus status) {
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

    public boolean canMoveTo(StrictCapitalCallOverrideStatus next) {
        switch (status) {
            case IDLE -> {
                return next == StrictCapitalCallOverrideStatus.WARMING;
            }
            case WARMING -> {
                return next == StrictCapitalCallOverrideStatus.READY || next == StrictCapitalCallOverrideStatus.DRAINING;
            }
            case READY -> {
                return next == StrictCapitalCallOverrideStatus.DRAINING;
            }
            case DRAINING -> {
                return next == StrictCapitalCallOverrideStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StrictCapitalCallOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict capital call override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) priority + (double) endsAt) * 100.0) / 100.0;
    }

    public StrictCapitalCallOverride copy() {
        return new StrictCapitalCallOverride(
                code,
                label,
                checksum,
                priority,
                budget,
                active,
                segment,
                pinned,
                endsAt,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
