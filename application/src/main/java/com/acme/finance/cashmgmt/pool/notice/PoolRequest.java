package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.text.Text;

/** A pool request. Its code is unique within a tenant. */
public final class PoolRequest {
    private String code;
    private String label;
    private String country;
    private final String title;
    private final int bookingDate;
    private final boolean visible;
    private final String category;
    private final int tenorDays;
    private int batchSize;
    private PoolRequestStatus status;

    public PoolRequest(
            String code,
            String label,
            String country,
            String title,
            int bookingDate,
            boolean visible,
            String category,
            int tenorDays,
            int batchSize,
            PoolRequestStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.title = title;
        this.bookingDate = bookingDate;
        this.visible = visible;
        this.category = category;
        this.tenorDays = tenorDays;
        this.batchSize = batchSize;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getTitle() {
        return title;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCategory() {
        return category;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public PoolRequestStatus getStatus() {
        return status;
    }

    public void setStatus(PoolRequestStatus status) {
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

    public boolean canMoveTo(PoolRequestStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PoolRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedTotal() {
        return Math.round((double) bookingDate * (double) tenorDays * 100.0) / 100.0;
    }

    public PoolRequest copy() {
        return new PoolRequest(
                code,
                label,
                country,
                title,
                bookingDate,
                visible,
                category,
                tenorDays,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
