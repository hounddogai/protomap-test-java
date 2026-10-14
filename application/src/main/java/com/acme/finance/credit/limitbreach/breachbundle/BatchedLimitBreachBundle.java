package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.kit.text.Text;

/** The record of a batched limit breach bundle and its current status. */
public final class BatchedLimitBreachBundle {
    private String code;
    private final String name;
    private final boolean visible;
    private final double threshold;
    private String unit;
    private String category;
    private final double principal;
    private BatchedLimitBreachBundleStatus status;

    public BatchedLimitBreachBundle(
            String code,
            String name,
            boolean visible,
            double threshold,
            String unit,
            String category,
            double principal,
            BatchedLimitBreachBundleStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.threshold = threshold;
        this.unit = unit;
        this.category = category;
        this.principal = principal;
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

    public boolean isVisible() {
        return visible;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrincipal() {
        return principal;
    }

    public BatchedLimitBreachBundleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedLimitBreachBundleStatus status) {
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

    public boolean canMoveTo(BatchedLimitBreachBundleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == BatchedLimitBreachBundleStatus.DRAINING || next == BatchedLimitBreachBundleStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == BatchedLimitBreachBundleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedLimitBreachBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched limit breach bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round((principal + threshold) * 100.0) / 100.0;
    }

    public BatchedLimitBreachBundle copy() {
        return new BatchedLimitBreachBundle(code, name, visible, threshold, unit, category, principal, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
