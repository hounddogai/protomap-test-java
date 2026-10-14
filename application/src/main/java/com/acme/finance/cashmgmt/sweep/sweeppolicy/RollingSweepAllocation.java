package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.text.Text;

/** The record of a rolling sweep allocation and its current status. */
public final class RollingSweepAllocation {
    private String code;
    private final String title;
    private int expiresAt;
    private String region;
    private String category;
    private final String checksum;
    private final double ratio;
    private RollingSweepAllocationStatus status;

    public RollingSweepAllocation(
            String code,
            String title,
            int expiresAt,
            String region,
            String category,
            String checksum,
            double ratio,
            RollingSweepAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.region = region;
        this.category = category;
        this.checksum = checksum;
        this.ratio = ratio;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getRatio() {
        return ratio;
    }

    public RollingSweepAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(RollingSweepAllocationStatus status) {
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

    public boolean canMoveTo(RollingSweepAllocationStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == RollingSweepAllocationStatus.ACTIVE || next == RollingSweepAllocationStatus.SUSPENDED;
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

    public void moveTo(RollingSweepAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling sweep allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedExposure() {
        return Math.round((double) expiresAt * ratio * 100.0) / 100.0;
    }

    public RollingSweepAllocation copy() {
        return new RollingSweepAllocation(code, title, expiresAt, region, category, checksum, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
