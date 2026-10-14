package com.acme.finance.credit.rating.entry;

import com.acme.finance.kit.text.Text;

/** A rating segment as the rating team keeps it. */
public final class RatingSegment {
    private final String code;
    private String name;
    private final double margin;
    private String costCenter;
    private String ownerId;
    private final double exposure;
    private final int sequence;
    private final String checksum;
    private final double ceiling;
    private final String source;
    private final double amount;
    private RatingSegmentStatus status;

    public RatingSegment(
            String code,
            String name,
            double margin,
            String costCenter,
            String ownerId,
            double exposure,
            int sequence,
            String checksum,
            double ceiling,
            String source,
            double amount,
            RatingSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.costCenter = costCenter;
        this.ownerId = ownerId;
        this.exposure = exposure;
        this.sequence = sequence;
        this.checksum = checksum;
        this.ceiling = ceiling;
        this.source = source;
        this.amount = amount;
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

    public double getMargin() {
        return margin;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getExposure() {
        return exposure;
    }

    public int getSequence() {
        return sequence;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getSource() {
        return source;
    }

    public double getAmount() {
        return amount;
    }

    public RatingSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(RatingSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RatingSegmentStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == RatingSegmentStatus.PUBLISHED || next == RatingSegmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rating segment", code);
    }

    public double effectiveLoad() {
        return Math.round(ceiling * amount * 100.0) / 100.0;
    }

    public RatingSegment copy() {
        return new RatingSegment(
                code,
                name,
                margin,
                costCenter,
                ownerId,
                exposure,
                sequence,
                checksum,
                ceiling,
                source,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
