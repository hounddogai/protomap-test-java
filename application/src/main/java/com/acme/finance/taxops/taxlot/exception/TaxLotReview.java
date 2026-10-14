package com.acme.finance.taxops.taxlot.exception;

import com.acme.finance.kit.text.Text;

/** One tax lot review, with what the planners need to act on it. */
public final class TaxLotReview {
    private final String code;
    private final String name;
    private final boolean pinned;
    private final int sequence;
    private final String currency;
    private final int graceDays;
    private final double ratio;
    private final String unit;
    private TaxLotReviewStatus status;

    public TaxLotReview(
            String code,
            String name,
            boolean pinned,
            int sequence,
            String currency,
            int graceDays,
            double ratio,
            String unit,
            TaxLotReviewStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.sequence = sequence;
        this.currency = currency;
        this.graceDays = graceDays;
        this.ratio = ratio;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCurrency() {
        return currency;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getRatio() {
        return ratio;
    }

    public String getUnit() {
        return unit;
    }

    public TaxLotReviewStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotReviewStatus status) {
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

    public boolean canMoveTo(TaxLotReviewStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == TaxLotReviewStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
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

    public void moveTo(TaxLotReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netTotal() {
        return Math.round((double) graceDays * ratio * 100.0) / 100.0;
    }

    public TaxLotReview copy() {
        return new TaxLotReview(code, name, pinned, sequence, currency, graceDays, ratio, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
