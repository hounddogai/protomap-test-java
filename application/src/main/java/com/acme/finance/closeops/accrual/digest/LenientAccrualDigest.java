package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.text.Text;

/** A lenient accrual digest as the accrual team keeps it. */
public final class LenientAccrualDigest {
    private String code;
    private final String name;
    private int endsAt;
    private final int sequence;
    private double minimum;
    private final int quantity;
    private final double score;
    private String region;
    private String currency;
    private LenientAccrualDigestStatus status;

    public LenientAccrualDigest(
            String code,
            String name,
            int endsAt,
            int sequence,
            double minimum,
            int quantity,
            double score,
            String region,
            String currency,
            LenientAccrualDigestStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.sequence = sequence;
        this.minimum = minimum;
        this.quantity = quantity;
        this.score = score;
        this.region = region;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getSequence() {
        return sequence;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getScore() {
        return score;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public LenientAccrualDigestStatus getStatus() {
        return status;
    }

    public void setStatus(LenientAccrualDigestStatus status) {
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

    public boolean canMoveTo(LenientAccrualDigestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LenientAccrualDigestStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == LenientAccrualDigestStatus.RESOLVED || next == LenientAccrualDigestStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == LenientAccrualDigestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LenientAccrualDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient accrual digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveLoad() {
        return Math.round(minimum * (double) sequence * 100.0) / 100.0;
    }

    public LenientAccrualDigest copy() {
        return new LenientAccrualDigest(
                code,
                name,
                endsAt,
                sequence,
                minimum,
                quantity,
                score,
                region,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
