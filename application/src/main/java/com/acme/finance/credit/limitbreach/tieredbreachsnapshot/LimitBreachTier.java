package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import com.acme.finance.kit.text.Text;

/** A limit breach tier as the limit breach team keeps it. */
public final class LimitBreachTier {
    private final String code;
    private String name;
    private int createdAt;
    private double exposure;
    private final String source;
    private final int limit;
    private final double ratio;
    private String checksum;
    private LimitBreachTierStatus status;

    public LimitBreachTier(
            String code,
            String name,
            int createdAt,
            double exposure,
            String source,
            int limit,
            double ratio,
            String checksum,
            LimitBreachTierStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.exposure = exposure;
        this.source = source;
        this.limit = limit;
        this.ratio = ratio;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getSource() {
        return source;
    }

    public int getLimit() {
        return limit;
    }

    public double getRatio() {
        return ratio;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public LimitBreachTierStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachTierStatus status) {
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

    public boolean canMoveTo(LimitBreachTierStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LimitBreachTierStatus.ACTIVE || next == LimitBreachTierStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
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

    public void moveTo(LimitBreachTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netTotal() {
        return Math.round(exposure * ratio * 100.0) / 100.0;
    }

    public LimitBreachTier copy() {
        return new LimitBreachTier(code, name, createdAt, exposure, source, limit, ratio, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
