package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.text.Text;

/** One commitment cycle, with what the planners need to act on it. */
public final class CommitmentCycle {
    private final String code;
    private final String title;
    private final double floorValue;
    private final String checksum;
    private final String region;
    private final int graceDays;
    private CommitmentCycleStatus status;

    public CommitmentCycle(
            String code,
            String title,
            double floorValue,
            String checksum,
            String region,
            int graceDays,
            CommitmentCycleStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.checksum = checksum;
        this.region = region;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getRegion() {
        return region;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public CommitmentCycleStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentCycleStatus status) {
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

    public boolean canMoveTo(CommitmentCycleStatus next) {
        switch (status) {
            case NEW -> {
                return next == CommitmentCycleStatus.RUNNING || next == CommitmentCycleStatus.FAILED;
            }
            case QUEUED -> {
                return next == CommitmentCycleStatus.RUNNING || next == CommitmentCycleStatus.DONE;
            }
            case RUNNING -> {
                return next == CommitmentCycleStatus.FAILED;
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

    public void moveTo(CommitmentCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedLoad() {
        return Math.round((floorValue - (double) graceDays) * 100.0) / 100.0;
    }

    public CommitmentCycle copy() {
        return new CommitmentCycle(code, title, floorValue, checksum, region, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
