package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.kit.text.Text;

/** A pending tax lot review. Its code is unique within a tenant. */
public final class PendingTaxLotReview {
    private final String code;
    private final String name;
    private final String reviewer;
    private final String channel;
    private final int capacity;
    private final boolean archived;
    private final int graceDays;
    private int revision;
    private final String description;
    private PendingTaxLotReviewStatus status;

    public PendingTaxLotReview(
            String code,
            String name,
            String reviewer,
            String channel,
            int capacity,
            boolean archived,
            int graceDays,
            int revision,
            String description,
            PendingTaxLotReviewStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.channel = channel;
        this.capacity = capacity;
        this.archived = archived;
        this.graceDays = graceDays;
        this.revision = revision;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getChannel() {
        return channel;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getDescription() {
        return description;
    }

    public PendingTaxLotReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PendingTaxLotReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingTaxLotReviewStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == PendingTaxLotReviewStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingTaxLotReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending tax lot review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveVolume() {
        return Math.round(((double) revision - (double) graceDays) * 100.0) / 100.0;
    }

    public PendingTaxLotReview copy() {
        return new PendingTaxLotReview(
                code,
                name,
                reviewer,
                channel,
                capacity,
                archived,
                graceDays,
                revision,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
