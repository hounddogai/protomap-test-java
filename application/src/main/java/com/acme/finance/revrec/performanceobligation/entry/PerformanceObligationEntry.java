package com.acme.finance.revrec.performanceobligation.entry;

import com.acme.finance.kit.text.Text;

/** One performance obligation entry, with what the planners need to act on it. */
public final class PerformanceObligationEntry {
    private final String code;
    private final String name;
    private final boolean pinned;
    private final String entityCode;
    private final double ratio;
    private final int limit;
    private final double discount;
    private PerformanceObligationEntryStatus status;

    public PerformanceObligationEntry(
            String code,
            String name,
            boolean pinned,
            String entityCode,
            double ratio,
            int limit,
            double discount,
            PerformanceObligationEntryStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.entityCode = entityCode;
        this.ratio = ratio;
        this.limit = limit;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getRatio() {
        return ratio;
    }

    public int getLimit() {
        return limit;
    }

    public double getDiscount() {
        return discount;
    }

    public PerformanceObligationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationEntryStatus status) {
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

    public boolean canMoveTo(PerformanceObligationEntryStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PerformanceObligationEntryStatus.PUBLISHED || next == PerformanceObligationEntryStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PerformanceObligationEntryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "performance obligation entry", code);
    }

    public double effectiveTotal() {
        return Math.round((discount + (double) limit) * 100.0) / 100.0;
    }

    public PerformanceObligationEntry copy() {
        return new PerformanceObligationEntry(code, name, pinned, entityCode, ratio, limit, discount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
