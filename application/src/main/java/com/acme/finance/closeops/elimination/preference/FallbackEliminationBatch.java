package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.text.Text;

/** A fallback elimination batch. Its code is unique within a tenant. */
public final class FallbackEliminationBatch {
    private String code;
    private String title;
    private final double principal;
    private String currency;
    private int endsAt;
    private final int startsAt;
    private int capacity;
    private final boolean visible;
    private final double threshold;
    private FallbackEliminationBatchStatus status;

    public FallbackEliminationBatch(
            String code,
            String title,
            double principal,
            String currency,
            int endsAt,
            int startsAt,
            int capacity,
            boolean visible,
            double threshold,
            FallbackEliminationBatchStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.currency = currency;
        this.endsAt = endsAt;
        this.startsAt = startsAt;
        this.capacity = capacity;
        this.visible = visible;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getThreshold() {
        return threshold;
    }

    public FallbackEliminationBatchStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackEliminationBatchStatus status) {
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

    public boolean canMoveTo(FallbackEliminationBatchStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FallbackEliminationBatchStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == FallbackEliminationBatchStatus.SUSPENDED;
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

    public void moveTo(FallbackEliminationBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback elimination batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedVolume() {
        return Math.round((principal - (double) endsAt) * 100.0) / 100.0;
    }

    public FallbackEliminationBatch copy() {
        return new FallbackEliminationBatch(
                code,
                title,
                principal,
                currency,
                endsAt,
                startsAt,
                capacity,
                visible,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
