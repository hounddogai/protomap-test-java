package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a performance obligation window and its current status. */
public final class PerformanceObligationWindow {
    private final String code;
    private String name;
    private int createdAt;
    private int expiresAt;
    private String notes;
    private final String reviewer;
    private final int retries;
    private final String costCenter;
    private final Map<String, String> attributes;
    private final int capacity;
    private PerformanceObligationWindowStatus status;

    public PerformanceObligationWindow(
            String code,
            String name,
            int createdAt,
            int expiresAt,
            String notes,
            String reviewer,
            int retries,
            String costCenter,
            Map<String, String> attributes,
            int capacity,
            PerformanceObligationWindowStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.notes = notes;
        this.reviewer = reviewer;
        this.retries = retries;
        this.costCenter = costCenter;
        this.attributes = attributes;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getRetries() {
        return retries;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getCapacity() {
        return capacity;
    }

    public PerformanceObligationWindowStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationWindowStatus status) {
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

    public boolean canMoveTo(PerformanceObligationWindowStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PerformanceObligationWindowStatus.APPROVED || next == PerformanceObligationWindowStatus.REJECTED;
            }
            case APPROVED -> {
                return next == PerformanceObligationWindowStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveValue() {
        return Math.round(((double) expiresAt + (double) createdAt) * 100.0) / 100.0;
    }

    public PerformanceObligationWindow copy() {
        return new PerformanceObligationWindow(
                code,
                name,
                createdAt,
                expiresAt,
                notes,
                reviewer,
                retries,
                costCenter,
                attributes,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
