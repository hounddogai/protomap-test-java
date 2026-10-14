package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.text.Text;

/** The record of a renewal checkpoint and its current status. */
public final class RenewalCheckpoint {
    private final String code;
    private String label;
    private int createdAt;
    private final double ratio;
    private String checksum;
    private RenewalCheckpointStatus status;

    public RenewalCheckpoint(
            String code,
            String label,
            int createdAt,
            double ratio,
            String checksum,
            RenewalCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.ratio = ratio;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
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

    public RenewalCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalCheckpointStatus status) {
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

    public boolean canMoveTo(RenewalCheckpointStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == RenewalCheckpointStatus.STOPPED;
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

    public void moveTo(RenewalCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "renewal checkpoint", code);
    }

    public double projectedVolume() {
        return Math.round((double) createdAt * ratio * 100.0) / 100.0;
    }

    public RenewalCheckpoint copy() {
        return new RenewalCheckpoint(code, label, createdAt, ratio, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
