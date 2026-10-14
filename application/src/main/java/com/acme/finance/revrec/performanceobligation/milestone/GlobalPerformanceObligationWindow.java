package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.text.Text;

/** A global performance obligation window. Its code is unique within a tenant. */
public final class GlobalPerformanceObligationWindow {
    private final String code;
    private final String name;
    private final int priority;
    private final int capacity;
    private final String segment;
    private final String costCenter;
    private final int retries;
    private int endsAt;
    private GlobalPerformanceObligationWindowStatus status;

    public GlobalPerformanceObligationWindow(
            String code,
            String name,
            int priority,
            int capacity,
            String segment,
            String costCenter,
            int retries,
            int endsAt,
            GlobalPerformanceObligationWindowStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.capacity = capacity;
        this.segment = segment;
        this.costCenter = costCenter;
        this.retries = retries;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getSegment() {
        return segment;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getRetries() {
        return retries;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public GlobalPerformanceObligationWindowStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPerformanceObligationWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalPerformanceObligationWindowStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == GlobalPerformanceObligationWindowStatus.PUBLISHED || next == GlobalPerformanceObligationWindowStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalPerformanceObligationWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global performance obligation window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "global performance obligation window", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) endsAt + (double) capacity) * 100.0) / 100.0;
    }

    public GlobalPerformanceObligationWindow copy() {
        return new GlobalPerformanceObligationWindow(
                code,
                name,
                priority,
                capacity,
                segment,
                costCenter,
                retries,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
