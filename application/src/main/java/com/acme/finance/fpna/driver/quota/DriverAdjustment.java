package com.acme.finance.fpna.driver.quota;

import com.acme.finance.kit.text.Text;

/** A driver adjustment as the driver team keeps it. */
public final class DriverAdjustment {
    private String code;
    private final String title;
    private String checksum;
    private final int graceDays;
    private final boolean pinned;
    private final String reviewer;
    private final int batchSize;
    private DriverAdjustmentStatus status;

    public DriverAdjustment(
            String code,
            String title,
            String checksum,
            int graceDays,
            boolean pinned,
            String reviewer,
            int batchSize,
            DriverAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.graceDays = graceDays;
        this.pinned = pinned;
        this.reviewer = reviewer;
        this.batchSize = batchSize;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public DriverAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(DriverAdjustmentStatus status) {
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

    public boolean canMoveTo(DriverAdjustmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == DriverAdjustmentStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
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
                return next == DriverAdjustmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(DriverAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "driver adjustment", code);
    }

    public double weightedVolume() {
        return Math.round((double) graceDays * (double) batchSize * 100.0) / 100.0;
    }

    public DriverAdjustment copy() {
        return new DriverAdjustment(code, title, checksum, graceDays, pinned, reviewer, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
