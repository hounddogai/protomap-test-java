package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.text.Text;

/** A weighted rating batch. Its code is unique within a tenant. */
public final class WeightedRatingBatch {
    private final String code;
    private final String name;
    private final String currency;
    private final String title;
    private final int tenorDays;
    private final String contactEmail;
    private int updatedAt;
    private final String externalRef;
    private final double maximum;
    private final double minimum;
    private WeightedRatingBatchStatus status;

    public WeightedRatingBatch(
            String code,
            String name,
            String currency,
            String title,
            int tenorDays,
            String contactEmail,
            int updatedAt,
            String externalRef,
            double maximum,
            double minimum,
            WeightedRatingBatchStatus status) {
        this.code = code;
        this.name = name;
        this.currency = currency;
        this.title = title;
        this.tenorDays = tenorDays;
        this.contactEmail = contactEmail;
        this.updatedAt = updatedAt;
        this.externalRef = externalRef;
        this.maximum = maximum;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCurrency() {
        return currency;
    }

    public String getTitle() {
        return title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getMinimum() {
        return minimum;
    }

    public WeightedRatingBatchStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedRatingBatchStatus status) {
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

    public boolean canMoveTo(WeightedRatingBatchStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == WeightedRatingBatchStatus.DRAINING || next == WeightedRatingBatchStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedRatingBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted rating batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "weighted rating batch", code);
    }

    public double effectiveVolume() {
        return Math.round(maximum * minimum * 100.0) / 100.0;
    }

    public WeightedRatingBatch copy() {
        return new WeightedRatingBatch(
                code,
                name,
                currency,
                title,
                tenorDays,
                contactEmail,
                updatedAt,
                externalRef,
                maximum,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
