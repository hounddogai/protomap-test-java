package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.text.Text;

/** A fallback amortization mapping. Its code is unique within a tenant. */
public final class FallbackAmortizationMapping {
    private String code;
    private String label;
    private final int bookingDate;
    private final String unit;
    private int endsAt;
    private final boolean pinned;
    private final double margin;
    private final int priority;
    private int revision;
    private final int expiresAt;
    private FallbackAmortizationMappingStatus status;

    public FallbackAmortizationMapping(
            String code,
            String label,
            int bookingDate,
            String unit,
            int endsAt,
            boolean pinned,
            double margin,
            int priority,
            int revision,
            int expiresAt,
            FallbackAmortizationMappingStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.unit = unit;
        this.endsAt = endsAt;
        this.pinned = pinned;
        this.margin = margin;
        this.priority = priority;
        this.revision = revision;
        this.expiresAt = expiresAt;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public String getUnit() {
        return unit;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getMargin() {
        return margin;
    }

    public int getPriority() {
        return priority;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public FallbackAmortizationMappingStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackAmortizationMappingStatus status) {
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

    public boolean canMoveTo(FallbackAmortizationMappingStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == FallbackAmortizationMappingStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == FallbackAmortizationMappingStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FallbackAmortizationMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback amortization mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveVolume() {
        return Math.round((margin - (double) expiresAt) * 100.0) / 100.0;
    }

    public FallbackAmortizationMapping copy() {
        return new FallbackAmortizationMapping(
                code,
                label,
                bookingDate,
                unit,
                endsAt,
                pinned,
                margin,
                priority,
                revision,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
