package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a commitment segment and its current status. */
public final class CommitmentSegment {
    private String code;
    private String label;
    private int startsAt;
    private double threshold;
    private final double principal;
    private final int graceDays;
    private final String category;
    private String checksum;
    private final double floorValue;
    private int version;
    private CommitmentSegmentStatus status;

    public CommitmentSegment(
            String code,
            String label,
            int startsAt,
            double threshold,
            double principal,
            int graceDays,
            String category,
            String checksum,
            double floorValue,
            int version,
            CommitmentSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.startsAt = startsAt;
        this.threshold = threshold;
        this.principal = principal;
        this.graceDays = graceDays;
        this.category = category;
        this.checksum = checksum;
        this.floorValue = floorValue;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getCategory() {
        return category;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public CommitmentSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CommitmentSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CommitmentSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedValue() {
        return Math.round((floorValue - threshold) * 100.0) / 100.0;
    }

    public CommitmentSegment copy() {
        return new CommitmentSegment(
                code,
                label,
                startsAt,
                threshold,
                principal,
                graceDays,
                category,
                checksum,
                floorValue,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
