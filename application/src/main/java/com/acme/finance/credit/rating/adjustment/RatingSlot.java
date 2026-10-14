package com.acme.finance.credit.rating.adjustment;

import com.acme.finance.kit.text.Text;

/** A rating slot as the rating team keeps it. */
public final class RatingSlot {
    private String code;
    private String name;
    private final double threshold;
    private int revision;
    private double score;
    private final double taxRate;
    private final double discount;
    private final double weight;
    private final int version;
    private int createdAt;
    private RatingSlotStatus status;

    public RatingSlot(
            String code,
            String name,
            double threshold,
            int revision,
            double score,
            double taxRate,
            double discount,
            double weight,
            int version,
            int createdAt,
            RatingSlotStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.revision = revision;
        this.score = score;
        this.taxRate = taxRate;
        this.discount = discount;
        this.weight = weight;
        this.version = version;
        this.createdAt = createdAt;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getDiscount() {
        return discount;
    }

    public double getWeight() {
        return weight;
    }

    public int getVersion() {
        return version;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public RatingSlotStatus getStatus() {
        return status;
    }

    public void setStatus(RatingSlotStatus status) {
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

    public boolean canMoveTo(RatingSlotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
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
                return next == RatingSlotStatus.DRAINING || next == RatingSlotStatus.STOPPED;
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

    public void moveTo(RatingSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedVolume() {
        return Math.round((taxRate - discount) * 100.0) / 100.0;
    }

    public RatingSlot copy() {
        return new RatingSlot(
                code,
                name,
                threshold,
                revision,
                score,
                taxRate,
                discount,
                weight,
                version,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
