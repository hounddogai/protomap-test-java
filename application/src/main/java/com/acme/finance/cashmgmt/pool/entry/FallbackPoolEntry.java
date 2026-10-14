package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.kit.text.Text;

/** A fallback pool entry. Its code is unique within a tenant. */
public final class FallbackPoolEntry {
    private final String code;
    private String label;
    private final double threshold;
    private final double interestRate;
    private String segment;
    private final double principal;
    private double discount;
    private FallbackPoolEntryStatus status;

    public FallbackPoolEntry(
            String code,
            String label,
            double threshold,
            double interestRate,
            String segment,
            double principal,
            double discount,
            FallbackPoolEntryStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.interestRate = interestRate;
        this.segment = segment;
        this.principal = principal;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public FallbackPoolEntryStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPoolEntryStatus status) {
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

    public boolean canMoveTo(FallbackPoolEntryStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == FallbackPoolEntryStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == FallbackPoolEntryStatus.REOPENED || next == FallbackPoolEntryStatus.ARCHIVED;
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

    public void moveTo(FallbackPoolEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback pool entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedLoad() {
        return Math.round(principal * discount * 100.0) / 100.0;
    }

    public FallbackPoolEntry copy() {
        return new FallbackPoolEntry(code, label, threshold, interestRate, segment, principal, discount, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
