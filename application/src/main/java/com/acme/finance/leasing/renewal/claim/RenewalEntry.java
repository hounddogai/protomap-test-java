package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.text.Text;

/** A renewal entry as the renewal team keeps it. */
public final class RenewalEntry {
    private String code;
    private String label;
    private final int capacity;
    private final double margin;
    private final String ownerId;
    private final String entityCode;
    private final String category;
    private RenewalEntryStatus status;

    public RenewalEntry(
            String code,
            String label,
            int capacity,
            double margin,
            String ownerId,
            String entityCode,
            String category,
            RenewalEntryStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.margin = margin;
        this.ownerId = ownerId;
        this.entityCode = entityCode;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMargin() {
        return margin;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getCategory() {
        return category;
    }

    public RenewalEntryStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RenewalEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == RenewalEntryStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RenewalEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "renewal entry", code);
    }

    public double weightedValue() {
        return Math.round(((double) capacity + margin) * 100.0) / 100.0;
    }

    public RenewalEntry copy() {
        return new RenewalEntry(code, label, capacity, margin, ownerId, entityCode, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
