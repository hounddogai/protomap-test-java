package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.text.Text;

/** A fallback tax return batch as the tax return team keeps it. */
public final class FallbackTaxReturnBatch {
    private final String code;
    private final String title;
    private final double discount;
    private final String description;
    private final double exposure;
    private int endsAt;
    private final double ratio;
    private final int expiresAt;
    private final int tenorDays;
    private FallbackTaxReturnBatchStatus status;

    public FallbackTaxReturnBatch(
            String code,
            String title,
            double discount,
            String description,
            double exposure,
            int endsAt,
            double ratio,
            int expiresAt,
            int tenorDays,
            FallbackTaxReturnBatchStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.description = description;
        this.exposure = exposure;
        this.endsAt = endsAt;
        this.ratio = ratio;
        this.expiresAt = expiresAt;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getDiscount() {
        return discount;
    }

    public String getDescription() {
        return description;
    }

    public double getExposure() {
        return exposure;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getRatio() {
        return ratio;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public FallbackTaxReturnBatchStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackTaxReturnBatchStatus status) {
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

    public boolean canMoveTo(FallbackTaxReturnBatchStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == FallbackTaxReturnBatchStatus.DONE || next == FallbackTaxReturnBatchStatus.FAILED;
            }
            case RUNNING -> {
                return next == FallbackTaxReturnBatchStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackTaxReturnBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback tax return batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedExposure() {
        return Math.round((exposure + (double) expiresAt) * 100.0) / 100.0;
    }

    public FallbackTaxReturnBatch copy() {
        return new FallbackTaxReturnBatch(
                code,
                title,
                discount,
                description,
                exposure,
                endsAt,
                ratio,
                expiresAt,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
