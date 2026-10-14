package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.text.Text;

/** A capped liquidity variance. Its code is unique within a tenant. */
public final class CappedLiquidityVariance {
    private String code;
    private final String label;
    private final boolean archived;
    private double ceiling;
    private final int bookingDate;
    private final String phone;
    private int tenorDays;
    private CappedLiquidityVarianceStatus status;

    public CappedLiquidityVariance(
            String code,
            String label,
            boolean archived,
            double ceiling,
            int bookingDate,
            String phone,
            int tenorDays,
            CappedLiquidityVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.ceiling = ceiling;
        this.bookingDate = bookingDate;
        this.phone = phone;
        this.tenorDays = tenorDays;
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

    public boolean isArchived() {
        return archived;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getPhone() {
        return phone;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public CappedLiquidityVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(CappedLiquidityVarianceStatus status) {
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

    public boolean canMoveTo(CappedLiquidityVarianceStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == CappedLiquidityVarianceStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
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

    public void moveTo(CappedLiquidityVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped liquidity variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedExposure() {
        return Math.round((double) tenorDays * ceiling * 100.0) / 100.0;
    }

    public CappedLiquidityVariance copy() {
        return new CappedLiquidityVariance(code, label, archived, ceiling, bookingDate, phone, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
