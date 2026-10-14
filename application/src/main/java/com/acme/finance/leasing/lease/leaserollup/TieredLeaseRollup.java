package com.acme.finance.leasing.lease.leaserollup;

import com.acme.finance.kit.text.Text;

/** A tiered lease rollup. Its code is unique within a tenant. */
public final class TieredLeaseRollup {
    private String code;
    private final String name;
    private int endsAt;
    private final int limit;
    private double floorValue;
    private final double margin;
    private final int attempts;
    private final String locale;
    private final double score;
    private final boolean approved;
    private final int quantity;
    private TieredLeaseRollupStatus status;

    public TieredLeaseRollup(
            String code,
            String name,
            int endsAt,
            int limit,
            double floorValue,
            double margin,
            int attempts,
            String locale,
            double score,
            boolean approved,
            int quantity,
            TieredLeaseRollupStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.limit = limit;
        this.floorValue = floorValue;
        this.margin = margin;
        this.attempts = attempts;
        this.locale = locale;
        this.score = score;
        this.approved = approved;
        this.quantity = quantity;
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

    public int getLimit() {
        return limit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getMargin() {
        return margin;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getLocale() {
        return locale;
    }

    public double getScore() {
        return score;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getQuantity() {
        return quantity;
    }

    public TieredLeaseRollupStatus getStatus() {
        return status;
    }

    public void setStatus(TieredLeaseRollupStatus status) {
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

    public boolean canMoveTo(TieredLeaseRollupStatus next) {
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
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == TieredLeaseRollupStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TieredLeaseRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered lease rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedTotal() {
        return Math.round((margin + (double) endsAt) * 100.0) / 100.0;
    }

    public TieredLeaseRollup copy() {
        return new TieredLeaseRollup(
                code,
                name,
                endsAt,
                limit,
                floorValue,
                margin,
                attempts,
                locale,
                score,
                approved,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
