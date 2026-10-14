package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.text.Text;

/** One allocation notice, with what the planners need to act on it. */
public final class AllocationNotice {
    private String code;
    private final String label;
    private final double margin;
    private String source;
    private final int attempts;
    private final int tenorDays;
    private String unit;
    private final String externalRef;
    private final int bookingDate;
    private final double exposure;
    private AllocationNoticeStatus status;

    public AllocationNotice(
            String code,
            String label,
            double margin,
            String source,
            int attempts,
            int tenorDays,
            String unit,
            String externalRef,
            int bookingDate,
            double exposure,
            AllocationNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.source = source;
        this.attempts = attempts;
        this.tenorDays = tenorDays;
        this.unit = unit;
        this.externalRef = externalRef;
        this.bookingDate = bookingDate;
        this.exposure = exposure;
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

    public double getMargin() {
        return margin;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getExposure() {
        return exposure;
    }

    public AllocationNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationNoticeStatus status) {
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

    public boolean canMoveTo(AllocationNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AllocationNoticeStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == AllocationNoticeStatus.RETIRED;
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

    public void moveTo(AllocationNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "allocation notice", code);
    }

    public double adjustedLoad() {
        return Math.round((double) tenorDays * (double) attempts * 100.0) / 100.0;
    }

    public AllocationNotice copy() {
        return new AllocationNotice(
                code,
                label,
                margin,
                source,
                attempts,
                tenorDays,
                unit,
                externalRef,
                bookingDate,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
