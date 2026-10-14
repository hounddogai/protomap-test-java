package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a allocation checkpoint and its current status. */
public final class AllocationCheckpoint {
    private String code;
    private String title;
    private double budget;
    private final Map<String, String> attributes;
    private int expiresAt;
    private final String unit;
    private AllocationCheckpointStatus status;

    public AllocationCheckpoint(
            String code,
            String title,
            double budget,
            Map<String, String> attributes,
            int expiresAt,
            String unit,
            AllocationCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.attributes = attributes;
        this.expiresAt = expiresAt;
        this.unit = unit;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getUnit() {
        return unit;
    }

    public AllocationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationCheckpointStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == AllocationCheckpointStatus.REOPENED || next == AllocationCheckpointStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "allocation checkpoint", code);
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

    public double effectiveTotal() {
        return Math.round((budget + (double) expiresAt) * 100.0) / 100.0;
    }

    public AllocationCheckpoint copy() {
        return new AllocationCheckpoint(code, title, budget, attributes, expiresAt, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
