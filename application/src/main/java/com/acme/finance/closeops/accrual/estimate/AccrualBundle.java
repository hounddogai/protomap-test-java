package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.text.Text;

/** A accrual bundle as the accrual team keeps it. */
public final class AccrualBundle {
    private final String code;
    private final String title;
    private final String name;
    private String entityCode;
    private final String unit;
    private int version;
    private int batchSize;
    private final int bookingDate;
    private final int limit;
    private AccrualBundleStatus status;

    public AccrualBundle(
            String code,
            String title,
            String name,
            String entityCode,
            String unit,
            int version,
            int batchSize,
            int bookingDate,
            int limit,
            AccrualBundleStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.entityCode = entityCode;
        this.unit = unit;
        this.version = version;
        this.batchSize = batchSize;
        this.bookingDate = bookingDate;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getUnit() {
        return unit;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getLimit() {
        return limit;
    }

    public AccrualBundleStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualBundleStatus next) {
        switch (status) {
            case NEW -> {
                return next == AccrualBundleStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == AccrualBundleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AccrualBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "accrual bundle", code);
    }

    public double weightedExposure() {
        return Math.round((double) version * (double) batchSize * 100.0) / 100.0;
    }

    public AccrualBundle copy() {
        return new AccrualBundle(code, title, name, entityCode, unit, version, batchSize, bookingDate, limit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
