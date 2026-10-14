package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.text.Text;

/** The record of a legacy validation segment and its current status. */
public final class LegacyValidationSegment {
    private final String code;
    private final String name;
    private final double discount;
    private final double taxRate;
    private int expiresAt;
    private LegacyValidationSegmentStatus status;

    public LegacyValidationSegment(
            String code,
            String name,
            double discount,
            double taxRate,
            int expiresAt,
            LegacyValidationSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.taxRate = taxRate;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public LegacyValidationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyValidationSegmentStatus status) {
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

    public boolean canMoveTo(LegacyValidationSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LegacyValidationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy validation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveLoad() {
        return Math.round((double) expiresAt * taxRate * 100.0) / 100.0;
    }

    public LegacyValidationSegment copy() {
        return new LegacyValidationSegment(code, name, discount, taxRate, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
